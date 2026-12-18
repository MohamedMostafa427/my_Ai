$(function() {
    new Vue({
        name: 'History',
        delimiters: ['%%', '%%'],
        el: '#my-orders-app',
        mixins: [Mixins.usid, Mixins.socials, GlobalMixins.orderStatuses],
        data() {
            return {
                orders: window.orders,
                langs: window.langDefines,
                lastUploadedSupportDocDate: window.lastUploadedSupportDocDate,
                updateInterval: {
                    interval: null,
                    iterationCount: 0
                }
            }
        },
        methods: {
            getOrderStatus(order) {
                if ('status_full' in order) {
                    return order.status_full;
                }
                const status = parseInt(order.status);
                let statusFull = null;
                switch (status) {
                    case this.ORDER_STATUSES.PENDING_PAYMENT:
                    case this.ORDER_STATUSES.CANCELLED:
                        if (this.ORDER_STATUSES.PENDING_PAYMENT === status && order.unix_date + (86400 * 3) > Date.now() / 1000) {
                            statusFull = ['progress', this.langs['_MY_ORDERS_ORDER_STATUS_PAYMENT_IN_PROGRESS_']];
                            break;
                        }
                        statusFull = ['progress', this.langs['_MY_ORDERS_ORDER_STATUS_CANCELLED_']];
                        break;
                    case this.ORDER_STATUSES.DELIVERED:
                    case this.ORDER_STATUSES.REPLACED:
                    case this.ORDER_STATUSES.PREORDER:
                    case this.ORDER_STATUSES.PENDING_REFUND:
                    case this.ORDER_STATUSES.AUTHORIZATION_VOIDED:
                    case this.ORDER_STATUSES.REFUND_REQUESTED:
                        statusFull = ['completed', this.langs['_MY_ORDERS_ORDER_STATUS_COMPLETED_']];
                        break;
                    case this.ORDER_STATUSES.REFUNDED:
                        for (let currentOrder of[order, ...order.pack_orders]) {
                            if (this.ORDER_STATUSES.REFUNDED !== currentOrder.status) {
                                return ['completed', this.langs['_MY_ORDERS_ORDER_STATUS_COMPLETED_']]
                            }
                        }
                        return ['refunded', this.langs['_MY_ORDERS_ORDER_STATUS_REFUNDED_']]
                    case this.ORDER_STATUSES.REFUSED:
                        statusFull = ['error', this.langs['_MY_ORDERS_ORDER_STATUS_REJECTED_']];
                        break;
                    case this.ORDER_STATUSES.PENDING_VERIFICATION:
                        statusFull = ['pending', this.langs[null === this.lastUploadedSupportDocDate || order.unix_date >= this.lastUploadedSupportDocDate ? '_MY_ORDERS_ORDER_STATUS_VERIFICATION_NEEDED_' : '_MY_ORDERS_ORDER_STATUS_VERIFICATION_IN_PROGRESS_']];
                        break;
                    case this.ORDER_STATUSES.WAITING_STOCK:
                        statusFull = ['pending', this.langs['_MY_ORDERS_ORDER_STATUS_WAITING_RESTOCK_']];
                        break;
                    case this.ORDER_STATUSES.AUTHORIZED:
                    case this.ORDER_STATUSES.PAYMENT_CAPTURED:
                        statusFull = ['progress', this.langs['_MY_ORDERS_ORDER_STATUS_TRANSACTION_IN_PROGRESS_']];
                        break;
                }
                let finalOrder = order;
                finalOrder.status_full = statusFull;
                let index = this.orders.indexOf(order);
                if (-1 === index) {
                    return;
                }
                Vue.set(this.orders, index, finalOrder);
                return statusFull;
            }, checkForUpdate() {
                this.updateInterval.iterationCount = 0;
                const self = this;
                this.updateInterval.interval = setInterval(function() {
                    if (self.updateInterval.iterationCount > 60) {
                        clearInterval(self.updateInterval.interval);
                    }
                    ++self.updateInterval.iterationCount;
                    let needUpdate = false;
                    for (let order of self.orders) {
                        if (order.is_final_state || order.unix_date + 600 < Date.now() / 1000) {
                            continue;
                        }
                        needUpdate = true;
                        $.ajax({
                            url: window.location.origin + window.location.pathname + order.order_id + '/',
                            data: {
                                process: 'update_status',
                                current_statuses: order.status,
                                usid: self.getUsid()
                            },
                            type: 'POST',
                            dataType: 'json',
                            success: function(data) {
                                if (!data.has_update) {
                                    return;
                                }
                                let index = self.orders.findIndex(function(currentOrder) {
                                    return currentOrder.order_id === order.order_id;
                                });
                                if (-1 === index) {
                                    return;
                                }
                                if (!data.order.pack_orders.length) {
                                    data.order.pack_orders = self.orders[index].pack_orders;
                                }
                                Vue.set(self.orders, index, data.order);
                            },
                            error: function() {
                                clearInterval(self.updateInterval.interval);
                            }
                        });
                    }
                    if (!needUpdate) {
                        clearInterval(self.updateInterval.interval);
                    }
                }, 5000);
            }, canDownloadCreditNote(order) {
                if (order.has_billing_address && 'Giftcard' !== order.p_payment_type) {
                    if (order.pack_orders) {
                        for (const pack_order of order.pack_orders) {
                            if (this.ORDER_STATUSES.REFUNDED === pack_order.status) {
                                return true;
                            }
                        }
                    }
                    return this.ORDER_STATUSES.REFUNDED === order.status;
                }
                return false;
            }
        },
        mounted() {
            this.checkForUpdate();
        }
    });
});

# HTB Labs: Part 25 - Network Enumeration with Nmap - Full Solutions

source: https://3bdo-fathi.github.io/posts/htb-academy-part-25-network-enumeration-with-nmap/

Series navigation (top of a post). Styles live in assets/css/editorial.css 

Welcome to Part 25 of our hands-on walkthrough series covering the Hack The Box (HTB) Academy Certified Penetration Testing Specialist (CPTS) track. This series breaks down offensive tradecraft from initial enumeration to privilege escalation, network pivoting, and Active Directory exploitation, focused on underlying mechanics and practical remediation.

In this installment, we conduct an exhaustive technical deep-dive into Network Enumeration with Nmap (Tier I • Medium • Offensive). We break down the underlying mechanics of advanced Nmap scanning techniques, host discovery, TCP/UDP port scans, service fingerprinting, Nmap Scripting Engine (NSE), and firewall evasion, dissect hands-on offensive vectors, analyze realistic defensive telemetry, and walk through the lab exercises step-by-step with practical methodology notes.

## Module Specifications & Target Architecture

| Attribute | Specification |

| Module Name | Network Enumeration with Nmap |

| Official HTB Academy Track | https://academy.hackthebox.com/module/19 |

| Curriculum Tier & Difficulty | Tier I • Medium |

| Certification Pathway | HTB Certified Penetration Testing Specialist (CPTS) (Part 25 of 41) |

| Author & Technical Attribution | Abdulrahman M. Fathi (0x3bdo) |

| Content Focus | Hands-on Walkthrough & Remediation |

## Key Technical Takeaways

- Scan Type Mechanics: Analyzes packet-level differences between TCP SYN (`-sS`), TCP Connect (`-sT`), UDP (`-sU`), and FIN/Null/Xmas scans.

- Host Discovery Optimization: Conducts fast network sweeps using ICMP echo (`-PE`), timestamp (`-PP`), and TCP SYN/ACK ping probes (`-PS`, `-PA`).

- Nmap Scripting Engine (NSE): Deploys specialized Lua scripts across categories (`vuln`, `auth`, `default`, `safe`) for automated vulnerability discovery.

- Firewall & IDS Evasion: Bypasses network inspection using packet fragmentation (`-f`), decoy addresses (`-D`), source port manipulation (`--source-port 53`), and data padding.

- Performance Tuning: Optimizes scanning speed and accuracy using timing templates (`-T0` through `-T5`) and min-rate parameters.

## Executive Summary & Assessment Scope

Nmap (Network Mapper) is the quintessential network discovery and vulnerability scanning tool used by security professionals worldwide. Efficient network enumeration requires an intimate understanding of low-level TCP/IP packet interactions and firewall filtering behaviors.

This module provides an exhaustive deep-dive into Nmap. We analyze packet captures of various scan types, deploy advanced NSE scripts to uncover vulnerabilities, bypass defensive firewall filters, optimize timing parameters, and extract all lab flags.

## Hands-on Lab Walkthrough & Methodology

### Network Enumeration with Nmap

Lab Question (Page 1): Based on the last result, find out which operating system it belongs to. Submit the name of the operating system as result.

Flag / Answer: `Windows`

#### Technical Methodology & Exploit Execution:

let’s take a look at the nmap scan:

The TTL (time to live) value of the response packet is 128, mostly associated
with windows. Also the packet size is 28 bytes.
*Source: ChatGPT:

[img: Figure 1.1 — Lab execution and output verification (Page 1)]

[img: Figure 1.2 — Lab execution and output verification (Page 1)]
Figure 1.2 — Lab execution and output verification (Page 1)

### Host and Port Scanning

Lab Question (Page 2): Find all TCP ports on your target. Submit the total number of found TCP ports as the answer.

Flag / Answer: `7`

#### Technical Methodology & Exploit Execution:

we will use the command:

```
1
nmap <target-IP> -p- | grep "open" | wc -l
```

(we count the amount of lines where the word ‘open’ is mentioned)

Lab Question: Enumerate the hostname of your target and submit it as the answer . (case-sensitive)

Flag / Answer: `NIX-NMAP-DEFAULT`

#### Technical Methodology & Exploit Execution:

We will run the command:

```
1
nmap <target-IP> -sV -sC | grep host -i
```

[img: Figure 2.1 — Lab execution and output verification (Page 2)]
Figure 2.1 — Lab execution and output verification (Page 2)

[img: Figure 2.2 — Lab execution and output verification (Page 2)]
Figure 2.2 — Lab execution and output verification (Page 2)

### Saving the Results

Lab Question (Page 3): Perform a full TCP port scan on your target and create an HTML report. Submit the number of the highest port as the answer .

Flag / Answer: `31337`

#### Technical Methodology & Exploit Execution:

let’s run the scan:

```
1
sudo nmap <target-IP> -p- -oA target
```

where ‘-oA’ outputs the scan result to a file called ‘target’:

While we can determine the highest port already, let’s get it to HTML report:

One of the output files from the scan is ‘target.xml’:

Let’s get it to html document with the tool ‘xsltproc’:
xsltproc target.xml -o target.html

[img: Figure 3.1 — Lab execution and output verification (Page 3)]
Figure 3.1 — Lab execution and output verification (Page 3)

[img: Figure 3.2 — Lab execution and output verification (Page 3)]
Figure 3.2 — Lab execution and output verification (Page 3)

Now let’s open the report on the browser. We will need the file’s full path:
realpath target.html

Now let’s enter in the browser URL:
/home/htb-ac-1099135/target.html

[img: Figure 4.1 — Lab execution and output verification (Page 4)]
Figure 4.1 — Lab execution and output verification (Page 4)

[img: Figure 4.2 — Lab execution and output verification (Page 4)]
Figure 4.2 — Lab execution and output verification (Page 4)

[img: Figure 4.3 — Lab execution and output verification (Page 4)]
Figure 4.3 — Lab execution and output verification (Page 4)

### Service Enumeration

Lab Question (Page 5): Enumerate all ports and their services. One of the services contains the flag you have to submit as the answer .

Flag / Answer: `HTB{pr0F7pDv3r510nb4nn3r}`

#### Technical Methodology & Exploit Execution:

we will run the command:

```
1
nmap 10.129.86.139 -p- -sV -sC
```

where ‘-sV’ and ‘-sC’ performs extra investigation on the service, including
among others: version detection, information obtaining and banner grabbing.
‘-p-‘ assures the scan is performed on all ports.:

*
*

The flag will appear on port 31337 ‘elite’ service scan.

[img: Figure 5.1 — Lab execution and output verification (Page 5)]
Figure 5.1 — Lab execution and output verification (Page 5)

[img: Figure 5.2 — Lab execution and output verification (Page 5)]
Figure 5.2 — Lab execution and output verification (Page 5)

### Nmap Scripting Engine

Lab Question (Page 6): Use NSE and its scripts to find the flag that one of the services contain and submit it as the answer.

Flag / Answer: `HTB{873nniuc71bu6usbs1i96as6dsv26}`

#### Technical Methodology & Exploit Execution:

Let’s run nmap vulnerability scan on the target machine port 80 (http):

```
1
sudo nmap <target-IP> -p 80 -sV --script vuln
```

We see the existence of ‘robots.txt’ file (instructions page for web-crawlers).
Let’s take a look in it:
`http://<target-IP>/robots.txt`

[img: Figure 6.1 — Lab execution and output verification (Page 6)]
Figure 6.1 — Lab execution and output verification (Page 6)

[img: Figure 6.2 — Lab execution and output verification (Page 6)]
Figure 6.2 — Lab execution and output verification (Page 6)

### Firewall and IDS/IPS Evasion - Easy Lab

Lab Question (Page 7): Our client wants to know if we can identify which operating system their provided machine is running on. Submit the OS name as the answer.

Flag / Answer: `Ubuntu`

#### Technical Methodology & Exploit Execution:

in principal, the command:

```
1
nmap <target-IP> -sV
```

will get the results:

However we wish to perform stealthy scan to raise a little alert as possible, we
will use the command:

```
1
2
sudo nmap <target-IP> -p 22 -sV -D RND:5 --disable-arp-ping
-Pn -e tun0
```

[img: Figure 7.1 — Lab execution and output verification (Page 7)]
Figure 7.1 — Lab execution and output verification (Page 7)

Where we run stealth scan against ssh port 22, with the following features:

Basically we employ decoy tactics to make the real scan less suspicious.

[img: Figure 8.1 — Lab execution and output verification (Page 8)]
Figure 8.1 — Lab execution and output verification (Page 8)

[img: Figure 8.2 — Lab execution and output verification (Page 8)]
Figure 8.2 — Lab execution and output verification (Page 8)

### Firewall and IDS/IPS Evasion - Medium Lab

Lab Question (Page 9): After the configurations are transferred to the system, our client wants to know if it is possible to find out our target’s DNS server version. Submit the DNS server version of the target as the answer .

Flag / Answer: `HTB{GoTtgUnyze9Psw4vGjcuMpHRp}`

#### Technical Methodology & Exploit Execution:

we will run the following command:

```
1
sudo nmap -sU -p 53 -D RND:5 --disable-arp-ping -Pn --max-retries 1 --host-timeout <target-IP> -sV
```

In addition to the stealth parameters, we will scan for UDP (‘-sU’), and for
versions (‘-sV’).

The sequence of command will also work:

```
1
2
3
sudo nmap --script-updatedb;
sudo nmap -sV --script=dns-nsid -p 53 -Pn --max-retries 1 --
host-timeout 30s <target-IP> -sU;
```

update the nmap script database

[img: Figure 9.1 — Lab execution and output verification (Page 9)]
Figure 9.1 — Lab execution and output verification (Page 9)

[img: Figure 9.2 — Lab execution and output verification (Page 9)]
Figure 9.2 — Lab execution and output verification (Page 9)

[img: Figure 10.1 — Lab execution and output verification (Page 10)]
Figure 10.1 — Lab execution and output verification (Page 10)

### Firewall and IDS/IPS Evasion - Hard Lab

Lab Question (Page 11): Now our client wants to know if it is possible to find out the version of the running services. Identify the version of service our client was talking about and submit the flag as the answer .

Flag / Answer: `HTB{kjnsdf2n982n1827eh76238s98di1w6}`

#### Technical Methodology & Exploit Execution:

we will adhere to the module section’s ‘Firewall and IDS/IPS Evasion’
and the question’s hint suggestion to scan target port 50000 from our source
port 53:

```
1
2
sudo nmap <target-IP> -p 50000 -sS -Pn -n --disable-arp-ping
--packet-trace --source-port 53
```

*note – not including source port 53 will not work, due to the assumption the
target port is expecting traffic from DNS service only. (due to firewall/IDS/IPS
rule.
For forther reading from the ‘Firewall and IDS/IPS Evasion’ section:
*

[img: Figure 11.1 — Lab execution and output verification (Page 11)]
Figure 11.1 — Lab execution and output verification (Page 11)

[img: Figure 11.2 — Lab execution and output verification (Page 11)]
Figure 11.2 — Lab execution and output verification (Page 11)

Anyway as we established port 50000 is open – let’s perform banner grabbing:

```
1
sudo ncat -nv --source-port 53 10.129.235.210 50000
```

*dont forget sudo as the source port is privileged one. *

[img: Figure 12.1 — Lab execution and output verification (Page 12)]
Figure 12.1 — Lab execution and output verification (Page 12)

## Enterprise Defense & Mitigation Blueprint

To neutralize the attack vectors demonstrated throughout this module, security engineers and infrastructure administrators should implement layered defense-in-depth controls:

- Principle of Least Privilege (PoLP): Strictly segregate administrative rights, isolate service accounts into managed domains (gMSAs), and strip unnecessary capabilities (`CAP_SETUID`, `SeImpersonatePrivilege`).

- Input Validation & Parameterization: Neutralize command injection, LFI, and parameter tampering at the source by utilizing strict type allowlists, parameterized ORMs, and secure input sanitization.

- Network Boundary Segmentation: Isolate sensitive internal management ports (SSH, WinRM, SMB, RDP, SQL) behind bastion hosts and multi-factor VPN gateways with network-level microsegmentation.

- Telemetry & Threat Detection: Forward audit logs (Sysmon, Windows Event Logs, Linux Auditd, Zeek) to a centralized SIEM with behavioral rules targeting anomalous process spawning (`cmd.exe` from `w3wp.exe`, unexpected SUID execution, or mass port probing).

## MITRE ATT&CK Mapping & Threat Matrix

| Security Domain | Mapping Specification |

| Primary Tactic | Enterprise Penetration Testing & Adversary Simulation |

| Mitre Techniques | T1595.001, T1046, T1018 |

| Common Weakness Enumerations | CWE-200 |

### Adversary Tradecraft & Technique Breakdown

| Technique ID | Technique Name | Tactic | Applied Offensive / Defensive Context |

| T1595.001 | Active Scanning: Scanning IP Blocks | Reconnaissance | Subnet host discovery and ping sweeps |

| T1046 | Network Service Discovery | Discovery | SYN, TCP connect, and UDP port scans |

| T1018 | Remote System Discovery | Discovery | OS detection and service version fingerprinting |

### Identified Common Weakness Enumerations (CWE)

- [CWE-200 : Information Exposure Through Banner and Network Metadata](https://cwe.mitre.org/data/definitions/200.html)

## Detection Engineering & Defensive Countermeasures

Modern enterprise security programs must implement proactive, layered defense-in-depth controls to detect and mitigate the techniques covered in this module:

- Configure network intrusion detection systems (Snort/Suricata) to alert on TCP scan signatures (SYN without ACK, FIN, Xmas, Null scans).

- Rate-limit ICMP echo requests and drop responses to unexpected network probes at edge firewalls.

- Suppress service banner version disclosure in daemon configurations (Apache `ServerTokens Prod`, OpenSSH banners).

## Authoritative References & Recommended Reading

- [HTB Academy: Network Enumeration with Nmap](https://academy.hackthebox.com/module/19) — Official Hack The Box curriculum track

- [Nmap Official Documentation & Book](https://nmap.org/book/man.html) — Authoritative manual for Nmap scanning techniques

- [Nmap Scripting Engine (NSE) Documentation](https://nmap.org/nsedoc/) — Official library of NSE automation scripts

- [RFC 793: Transmission Control Protocol](https://www.ietf.org/rfc/rfc793.txt) — TCP specifications regarding flag handling

 Fast Lab Solutions & Flags Summary Cheatsheet Component 

Exercise Summary

### Questions & Targets Summary

        Quick reference table of questions, target commands, and checkpoints covered in this module.
      

0 Questions

| Page / # | Lab Question | Flag / Answer | Walkthrough |

 Bottom Series Next/Previous Controls 

← Previous in series HTB Labs: Part 24 - Introduction to Penetration Testing - Full Solutions
Next in series → HTB Labs: Part 26 - Attacking Web Applications with Ffuf - Full Solutions

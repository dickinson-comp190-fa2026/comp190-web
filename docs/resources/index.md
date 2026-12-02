# Detailed schedule and resources

## Class 13

* HW12 quiz
* course evals: <https://dickinson.campuslabs.com/eval-home/direct/1128756>
* review of merge conflicts: [12-S-MergeConflicts.pptx](../materials/12-S-MergeConflicts.pptx)
* overview of navigating code: [13-S-NavigatingCode.pptx](../materials/13-S-NavigatingCode.pptx)
* demo HW13 quiz solutions using [dates.md](./class13/dates.md), [UselessExample.java](./class13/UselessExample.java)


## Class 12

* Quiz
* catchup: complete FarmData elements of HW9, 10, 11 so that we can all observe merge conflicts... make sure you
  * claimed a round1 issue (HW9)
  * submitted a PR that will close the round1 issue (HW10)
  * the instructor has merged your PR and the issue is closed
  * claimed a round2 issue (HW11)
  * submitted a PR that will close the round2 issue (HW11)
  * instructor will then merge a PR that will create a merge conflict with your PR, so you are ready for HW12
* discuss R12



## Class 11

* Quiz
* discuss:
  * Git staging and branching (what are they for?) -- demo using COMP190 website
  * Git CLI vs GUI (e.g. VSCode)
  * using aliases with git: [examples](./class11/git_alias_examples.md)
  * AI commit messages
  * `.gitignore` (create using AI?)
* slides for GitKit Ch4 (HW11). (All slides are available from GitKit section 1.1.10.)
* go over HW11 quiz questions
* check:
  * has everyone claimed an issue?
  * has everyone submitted a satisfactory PR?
* Remaining time:
  * claim issue
  * fix PR -- get it merged by instructor
  * (optional) work on HW11

## Class 10

* Quiz
* writing exercise from last time: review, revise, discuss with peer
  * If you missed it, complete the [writing exercise][handoutLink] and bring to my office hour to discuss.
  * upload to your WiD repo at <https://github.com/Dickinson-COMP-WiD/yourDickinsonLogin> (you may need to accept invite on github.com first)
* discuss homework
* discuss R10

## Class 9

Discussion of mid-semester feedback

For HW9, the textbook and the link needed for the fork of FarmData2 are available on the [Readings](../readings/) page.

Talk on copyright law and AI -- tomorrow Thursday Oct 29th in the Stafford lecture room of Rector, starts at noon.

Required event tomorrow evening 10/29 -- Ethics symposium, Stern 5pm

Writing exercise based on [handout][handoutLink] (respond to NYTimes article)

Discussion of the writing exercise if time.

## Class 8

* [mid-semester survey form](https://forms.cloud.microsoft/Pages/ResponsePage.aspx?id=VbAyYrl2E0ybiLVirn22-2zFL4dI9oNMmoALudp-AK9UMjNMOUQ1U1RHVEk3T0wxU1hPV0NYM1lPSi4u)
* quiz + simultaneously check handwritten notes for R08
* discussion of AI and copyright
* research in teams (Team 1 start with question 1, Team 2 start with question 2, Team 3 start with question 3):

  | team number | manager | reporter |       |       |
  |-------------|---------|----------|-------|-------|
  | 1           | Mahir   | Daria    | Eden  |       |
  | 2           | Barbara | Rayyan   | Simon |       |
  | 3           | Theo    | Khang    | Aniya | Norah |

  1. What is the current policy of the linux kernel for accepting AI-generated code? Explain reasoning for the policy and any recent changes.
  2. How about book publishers and their policies on AI-generated content? Choose one or more of the following and investigate their policy:
     * Penguin Random House
     * HarperCollins
     * Simon & Schuster
     * Macmillan Publishers
     * Hachette Book Group  
    Also report on any recent changes in publishing industry practices.
  3. How about TV news organizations and their policies on AI-generated content? Choose one or more of the following and investigate their policy:
     * CNN
     * Fox News
     * MSNBC
     * BBC News
     * Al Jazeera  
    Also report on any recent changes in TV news industry practices.

## Class 7

* quiz
* questions, demos, discussion
* powerpoint (Prof Braught's slides) for FOSS structures: [07-S-ProjectStructures.pptx](../materials/07-S-ProjectStructures.pptx)
* remaining time: work on homework 7.

## Class 6

* quiz + simultaneously check handwritten notes for R06
* explanation of how Linux knows who can sudo
* HW questions
* any student demos?
* hw6 quiz questions: Answers are _not_ provided this week. Please create suitable answers as part of your homework research.
* discuss R06

## Class 5

* quiz
* HW questions
* any student demos?
* Prof Braught's slides for Docker: [05-S-Docker.pptx](./class05/05-S-Docker.pptx)
* hw5 quiz questions
* hw5 demos
  * run apache and edit the `index.html` file on a GCP machine, view from local machine: [apache GCP quickstart](./apache_gcp_quickstart.md)
  * run web server in a docker container, view `index.html` via `curl http://localhost:8080`
  * edit `index.html` outside the container then restart, show new view

## Class 4

* quiz + simultaneously check handwritten notes for R04
* discuss R04
* HW questions
* any student demos?
* hw4 demos
  * `env`, `export`, `sudo`
  * probably skip: `groups`, `sudo apt update`, `sudo apt install cowsay`, install Java and run Java program
* hw4 quiz questions

## Class 3

* quiz
* for next week:
  * note the required reading (about 6 pages -- skip sections 2-4 & 7-9)
  * note the new [discussion rules](../discussion-participation.md)
* any student demos?
* hw3 demos and experiments (includes optional content):
  * stdin, stdout, stderr (`ls /tmp /nonexistent`, `ls /tmp /nonexistent 1>ls-out.txt 2>ls-err.txt`, `ls /tmp /nonexistent 2>/dev/null`, `ls /tmp /nonexistent 1>/dev/null`)
  * redirection (`<`, `>`, `>>`)
  * pipes (`|`)
  * file permissions (`chmod a+x hi.sh`, `chmod 644 hi.py`, `chmod 755 hi.sh`)
  * quiz questions
* Any remaining time: work on homework

## Class 2

* quiz
* questions on syllabus
* sign up for ethics symposium: <https://tinyurl.com/dson-ethics-ai-2026>
* student demos:
  * Theo: Docker and Tiger VNC
  * Rayyan: WSL in VS Code
  * anyone else?
* discuss Torvalds (1991)
* hw2 demos:
  * `nano hi.sh` + `hi.py`
  * others as desired (and check quiz questions)

## Class 1

* syllabus: Read carefully and bring questions next time
* HW1: Complete before next time and be ready for a quiz at the start of class. The likely types of quiz questions are given on the homework.
* demo of linux
  * instructor will show GCP
  * any volunteers to demo WSL, Docker, or Multipass?
* go over quiz questions for next week
* note the required reading for next week
* make initial activity log post for HW1
* free time for HW1

[handoutLink]: https://dickinson0.sharepoint.com/:w:/s/COMP190fall2026/IQDGY6cwh1i7Q5VTOaKO2RTuAd3ZbDa6JRBdYgBmFfEG3pA?e=uzZ9Qj

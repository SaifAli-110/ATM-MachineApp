# This ATM Machine Application is a console-based Java project designed to simulate the core functionalities of a real-world bank teller machine. It leverages 
# Object-Oriented Programming (OOP) principles to manage account balances and handle secure transactions.

# Project Objectives
# The primary goal of this application is to provide a user-friendly interface for performing essential banking tasks:
# Secure Access: Validates user identity via a pre-defined 4-digit PIN.
# Balance Management: Real-time tracking of funds within a session.
# Transaction Processing: Support for depositing and withdrawing funds with validation logic to prevent negative deposits or overdrafts.
# User Experience: Includes time-stamping, auditory feedback (beeps), and simulated processing delays to mimic a real ATM.

# Key Features & Logic
# 1. Core Banking Operations
# The ATM class encapsulates the financial logic:
# CheckBalanced(): Displays the current status of the user's funds.
# Withdraw(): Ensures the user has sufficient funds before allowing a deduction, preventing an account from going below zero.
# Deposit(): Validates that the input is positive before updating the CurrentBalanced variable.


# 2. Security Simulation
# The application uses a simple but effective flow to ensure security:
# PIN Verification: Compares the user's input against a stored variable (5247). If the PIN is incorrect, the program terminates immediately using System.exit(0).
# Session Control: A while(true) loop keeps the session active until the user explicitly chooses the "Cancel Transaction" option.


# 3. Technical Implementation Details
# Time & Date API: Utilizes java.time.LocalDate and LocalTime to provide a professional transaction header.
# Thread Handling: Uses Thread.sleep(3000) to simulate the "reading card" phase, enhancing the realism of the simulation.
# AWT Toolkit: Employs Toolkit.getDefaultToolkit().beep() to provide audio cues once the "card" is processed.
# Scanner Class: Facilitates interactive user input for selecting menu options and entering amounts.
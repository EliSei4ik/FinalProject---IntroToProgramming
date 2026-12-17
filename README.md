# Final Intro to Programming Project 2026

**Author:** Elisei Lutcenko  
**Student ID:** 2690897

## Overview
A Java Maven project modeling a school course management system with JUnit 5 testing. It manages students, departments, courses, Canadian addresses, weighted assignments, random score simulation, and formatted grade tables.

## Classes
- `Address` (with `Province` enum): Stores and validates Canadian addresses and `CDCDCD` type postal codes.
- `Department`: Creates departments with auto-incrementing IDs (`D01`, `D02`, ...) and validated title-case names.
- `Student` (with `Gender` enum): Manages students (`S000001`, ...) and course registration/dropping.
- `Assignment`: Tracks weights, student scores, averages, and random score generation.
- `Course`: Connects departments, assignments, and students (`C-D01-01`), validates 100% total weights, and displays formatted score tables.
- `util.Util`: Provides `toTitleCase(String)` for formatting names.
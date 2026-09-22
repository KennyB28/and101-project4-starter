# Project 4 - CodeMath: Tip Calculator

Submitted by: **Kenny Benton Jr.**

Time spent: **3** hours spent in total

## Summary

**CodeMath Tip Calculator** is an Android app that calculates the tip amount per person based on the bill amount, tip percentage, and number of people splitting the bill. The app features clean input fields, radio buttons for tip selection, and real-time calculations using ViewBinding.

If I had to describe this project in three (3) emojis, they would be: **💰 🧮 👥**

## Application Features

The following REQUIRED features are completed:

- [x] At least one (1) user input (EditText for bill amount)
- [x] At least one (1) interactive View (Calculate button)
- [x] At least one (1) output of a calculation (TextView showing tip per person)

The following STRETCH features are implemented:

- [x] Implement ViewBinding to reduce boilerplate code
- [x] Add additional functionality (number of people field to split tip)

## Video Walkthrough

Here's a video walkthrough showing the app in action:

[Video Walkthrough](https://drive.google.com/file/d/1yydLUxuxi0QrRHMmzi5oidb7DNKCnmR3/view?usp=sharing)

## Notes

- Used ViewBinding to eliminate findViewById() calls and reduce boilerplate
- Added a "number of people" field to calculate tip per person
- Implemented RadioButtons for easy tip percentage selection (15%, 18%, 20%)
- Used TextChangedListener pattern for real-time updates
- Handles edge cases with default values (0.0 for bill, 1 for people)

## License

Copyright 2026 Kenny Benton Jr.

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.

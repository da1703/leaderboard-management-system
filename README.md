Leaderboard Management System (Java + DSA)

A simple console-based leaderboard system built using Java and Data Structures (HashMap, ArrayList, Sorting).
This mini-project allows you to add players, update scores, remove players, and display a sorted leaderboard.

🚀 Features

✔ Add a new player
✔ Update an existing player’s score
✔ View leaderboard sorted in descending order of score
✔ Remove a player
✔ Menu-driven console interface
✔ Built using DSA concepts (HashMap + Sorting)

🧠 Data Structures Used
🔹 HashMap

Used to store player names and scores:

HashMap<String, Integer> leaderboard;

🔹 ArrayList + Sorting

Used to sort players by score:

List<Map.Entry<String, Integer>> list = new ArrayList<>(leaderboard.entrySet());
list.sort((a, b) -> b.getValue() - a.getValue());

📂 Project Structure
LeaderboardSystem.java
README.md

▶️ How to Run

Install Java (JDK 8 or above)

Compile the program:

javac LeaderboardSystem.java


Run the program:

java LeaderboardSystem

📝 Code Overview

The program runs inside a while(true) loop and offers users a simple menu:

Options:

Add/Update player

View leaderboard

Remove player

Exit

Sorting ensures players always appear from highest score → lowest score.

# Mansion Hunt
Project Milestone: 2

The inventory has been updated and I have fixed basic bugs. Before the inventory was an arraylist that contained string values, 
now it collects objects from the class "InItem." This update allows the arraylist to keep track of the quantities of each item where 
before it could only keep track of the string values. I also added some more changes that fixed some issues with how the inventory functions
such as making the InventoryManager class static so the same inventory is used across all classes. I also put an "@Override" line 
above the toString() method in the InItem class which allows the arraylist to keep track of a formatted string representation for each 
memory address. I also added a method called 
removeItem() which allows items to be removed or for the quantities of items to be decreased. I also attempted to combine 
the InventoryManager and InItem classes into one file for organizational purposes, but in order to do this I would have to 
make InItem private. This would mean only InventoryManager could use this class and that was affecting the programs 
ability to run, so I put the files back into separate files and I plan to keep the inventory organized this way permanently.

I plan to add an optional command to view a map that expands the farther you progress. Meaning that when you enter a room it is
added to the map. I would also like to add another optional command that shows the player their current objective to help them progress.
I also plan to add more rooms.

Project Milestone: Final

I added more rooms and puzzles. I also fixed some of the text. There wasn't much I needed to change with the code I had
written so far. I chose not to add a map feature or objectives option because I decided they wouldn't improve the game much,
and it would be more worth it to spend my time coming up with interesting puzzles.

## Directions
This is an escape room game where you play as a thief breaking into a mansion in order to find an unknown treasure.
You will need to collect certain items and certain quantities of item to progress so search everywhere.
Some items are optional to collect but may change the outcome of the game.
To play type the letter next to the command you want to make and press enter. 

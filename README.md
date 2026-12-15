 finalprojectOS
Java Operating Systems Simulator with CPU Scheduling, Memory Allocation, and Page Replacement
Operating Systems Simulator

Project Overview

The Operating Systems Simulator is a Java application developed using Apache NetBeans and Java Swing.

The project helps students understand important Operating Systems concepts through a simple graphical user interface (GUI).

The simulator includes three main modules:

1. CPU Scheduling
2. Contiguous Memory Allocation
3. Page Replacement

Users can enter values, run different algorithms, and view the results.

 1. CPU Scheduling

The CPU Scheduling module includes four algorithms:

- First Come First Served (FCFS): Runs processes in the order they arrive.
- Shortest Job First (SJF) Non-Preemptive: Runs the shortest available process until it finishes.
- Shortest Job First (SJF) Preemptive: Runs the process with the shortest remaining time. A running process can be stopped.
- Round Robin (RR):Gives each process a fixed amount of CPU time called a time quantum.

Features

- Enter the number of processes.
- Enter arrival time and burst time.
- Select a scheduling algorithm.
- Enter a time quantum for Round Robin.
- Calculate waiting time and turnaround time.
- Display average waiting time and turnaround time.
- Show Gantt charts.
- Compare all four algorithms on the same page.
- Check invalid inputs and display error messages.

 2. Contiguous Memory Allocation

The Memory Allocation module includes three algorithms:

- First Fit: Selects the first memory block with enough space.
- Best Fit: Selects the smallest memory block with enough space.
- Worst Fit: Selects the largest memory block with enough space.

 Features
- Enter the number of memory blocks and processes.
- Enter memory block sizes and process sizes.
- Select an allocation algorithm.
- Support memory units such as Bytes, KB, MB, and GB.
- Convert memory sizes into bytes for calculations.
- Display the allocated block for each process.
- Show the remaining memory.
- Show whether each process was allocated.
- Check invalid inputs.

The Memory Allocation GUI and its three algorithms are combined into one Java class.

3. Page Replacement

The Page Replacement module includes three algorithms:

- FIFO (First In First Out): Replaces the page that entered memory first.
- Optimal: Replaces the page that will not be used for the longest time in the future.
- LRU (Least Recently Used):Replaces the page that has not been used for the longest time.

 Features

- Enter the number of frames.
- Enter the page reference string.
- Run all three algorithms.
- Display page hits and page faults.
- Calculate hit ratio and fault ratio.
- Show frame diagrams.
- Display step-by-step results.
- Compare the three algorithms vertically on the same page.
- Use scrolling to view all results.

4. Main Menu

The project includes a main menu that connects the three modules.

The main menu has four buttons:

- CPU Scheduling: Opens the CPU Scheduling simulator.
- Memory Allocation:Opens the Memory Allocation simulator.
- Page Replacement: Opens the Page Replacement simulator.
- Exit:Closes the application.

The GUI uses a simple design with a pink color theme.

 5. Tools and Technologies

- Java:Used to develop the algorithms and application.
- Java Swing:Used to create the graphical user interface.
- Apache NetBeans:Used to write, run, and test the Java code.
- GitHub: Used to store and share the project.

6. How to Run the Project

1. Download the project from GitHub.
2. Extract the ZIP file if needed.
3. Open Apache NetBeans.
4. Select File → Open Project.
5. Choose the OS Simulator project folder.
6. Make sure Java is installed.
7. Open `MainMenu.java` inside the `os_simulator` package.
8. Right-click the file and select Run File.
9. Select a module from the main menu.
10. Enter the required inputs and run the simulation.

 7. Main Java Files

MainMenu.java
Creates the main menu and connects the three modules.

CPUSchedulingFCFSSJF.java

Contains the CPU Scheduling GUI and the four scheduling algorithms.

MemoryAllocationGUI.java

Contains the Contiguous Memory Allocation GUI and the three allocation algorithms.

PageReplacement.java

Contains the Page Replacement GUI and the FIFO, Optimal, and LRU algorithms.

 8. Testing

The project was tested using different input values to check the results of each algorithm.

The testing included:

- Running CPU Scheduling algorithms using different arrival times and burst times.
- Checking waiting time and turnaround time.
- Testing memory allocation with different block and process sizes.
- Testing page replacement using different frame numbers and page reference strings.
- Checking error messages for invalid inputs.
- Checking that the main menu opens each module correctly.

 9. Project Limitations

- The simulator demonstrates algorithms but does not control a real operating system.
- CPU Scheduling does not include context-switching time.
- Only the selected algorithms are supported.
- Large inputs may make some results difficult to view.
- The application does not provide a direct option to export results.
10. Future Improvements

In the future, the project can be improved by:

- Adding more Operating Systems algorithms.
- Adding an option to save results as PDF or Excel files.
- Improving the graphs and visual displays.
- Adding more comparison features.
- Supporting larger input values.
 Conclusion

The Operating Systems Simulator helps students understand CPU Scheduling, Memory Allocation, and Page Replacement.

It provides a simple way to enter data, run algorithms, and compare results using tables and diagrams.

The project was developed using Java and Java Swing, with a graphical interface designed to make Operating Systems concepts easier to understand.

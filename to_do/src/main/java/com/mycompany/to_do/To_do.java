/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.to_do;

/**
 *
 * @author admin
 */
import java.util.Scanner;
public class To_do {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] task = new String[100];
        boolean[] completed = new boolean[100];
        int taskcount = 0;
        
        int choice;
        
        do{
            System.out.println("==== To-Do List Manager ====");
            System.out.println("1. Add task");
            System.out.println("2. Mark task as Done");
            System.out.println("3. Delete task");
            System.out.println("4. View Tasks");
            System.out.println("5. Exit");
            
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            
            switch(choice){
                case 1:
                System.out.print("Enter task description: ");
                sc.nextLine(); // consume leftover newline if coming from nextInt() or nextDouble()
                task[taskcount] = sc.nextLine(); // read actual task description
                completed[taskcount] = false;
                taskcount++;
                System.out.println("Task added successfully!");
                break;

                    
                case 2://mark as done
                    if(taskcount == 0){
                        System.out.println("No task to mark as done");
                        break;
                    }
                    System.out.println("Enter task number to mark as done (1-" + taskcount + "): ");
                    int done = sc.nextInt() - 1;
                    sc.nextLine();
                    
                    if (done >= 0 && done < taskcount){
                        completed[done] = true;
                        System.out.println("Task marked as done!");
                    } else {
                        System.out.println("Invalid task number.");
                    }
                    break;
                case 3: //delete task
                    if(taskcount == 0){
                        System.out.println("No tasks to delete.");
                        break;
                    }      
                    System.out.println("Enter task number to delete (1-" + taskcount + "): ");
                    int delete = sc.nextInt() - 1;
                    sc.nextLine();
                    
                    if (delete >= 0 && delete < taskcount){
                        for(int i = 0; i < taskcount - 1; i++){
                            task[i] = task[i + 1];
                            completed[i] = completed[i + 1];                        
                        }
                        taskcount--;    
                        System.out.println("Task Deleted successfully");                       
                    } else {
                        System.out.println("Invalid task number");
                    }
                    break;
               case 4: // View Tasks
                    if (taskcount == 0) {
                        System.out.println("No tasks to display.");
                    } else {
                        System.out.println("\n--- Tasks ---");
                        for (int i = 0; i < taskcount; i++) {
                            String status = completed[i] ? "Done" : "Pending";
                            System.out.println((i + 1) + ". " + task[i] + " [" + status + "]");
                        }
                    }
                    break;
                    
                case 5:// exit
                    System.out.println("Exiting To-Do List Manager...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again");
                    
            }
        } while(choice != 5);
    }
}

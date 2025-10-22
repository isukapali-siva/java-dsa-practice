public class Day2_BasicsOfThreads {
    public static void main(String[] args) throws InterruptedException {

        /**Thread in java(here will not talk about executors and thread pools just basic understanding of thread)
         * -> A thread is a lightweight subprocess, the smallest unit of processing that can be scheduled by an operating system /JVM.
         * ->Think of program(process) is like a restaurant kitchen and threads are the chefs working in that kitchen.Each chef(thread) can work on different tasks simultaneously, allowing multiple dishes to be prepared at the same time.
         * ->In Java, threads are represented by the java.lang.Thread class.
         * ->we have two types of threads in java .Platform Threads and Virtual Threads (introduced in Java 19 as a preview feature and stable in later versions)
         * ->Platform Threads are the traditional threads that map directly to native operating system threads.Virtual Threads are lightweight threads that are managed by the Java Virtual Machine (JVM) rather than the operating system.
         * ->Creating and managing threads allows for concurrent execution of code, which can improve the performance of applications, especially in scenarios involving I/O operations or tasks that can be performed in parallel.
         * ->cpu -bound ,short-lived tasks will prefer the platform threads
         * -> I/O heavy. Concurrency workloads  will prefer the virtual threads
         * How virtal thread work internally -->it run on top of platform thread.when virtual thread is blocked the platform thread is released to run other virtual threads.when the blocking operation is completed the virtual thread is resumed on a platform thread
         * ->Creating a  platform thread in java
         */

        Thread platformThread1 = new Thread(() -> {
            for (int i = 1; i <= 20; i++) {
                IO.println("Thread 1 - Count: " + i);
                try {
                    Thread.sleep(500); // Sleep for 500 milliseconds
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    } else {
                        IO.println("Exception occurred: " + e.getMessage());
                    }
                }

            }
        });

        Thread platformThread2 = Thread.ofPlatform().start(() -> {
            for (int i = 1; i <= 20; i++) {
                IO.println("Platform Thread 2 _ Count::" + i);
                try {
                    Thread.sleep(400);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });

        Thread platformThread3 = Thread.ofPlatform().unstarted(() -> {
            for (int i = 1; i <= 20; i++) {
                IO.println("Platform Thread 3 _ Count::" + i);
                try {
                    Thread.sleep(400);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });


        //creating the virtual Thread
        Thread virtualThread1 = Thread.startVirtualThread(() -> {
            for (int i = 1; i <= 20; i++) {
                IO.println("Virtual Thread - Count: " + i);
                try {
                    Thread.sleep(300); // Sleep for 300 milliseconds
                } catch (Exception e) {
                    if (e instanceof InterruptedException) {
                        Thread.currentThread().interrupt();
                    } else {
                        IO.println("Exception occurred: " + e.getMessage());
                    }
                }
            }
        });

        Thread virtualThread2 = Thread.ofVirtual().start(() -> {
            for (int i = 1; i <= 5; i++) {
                IO.println("Virtual Thread 2 _ Count::" + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });


        Thread virtualThread3 = Thread.ofVirtual().unstarted(() -> {
            for (int i = 1; i <= 5; i++) {
                IO.println("Virtual Thread 3 _ Count::" + i);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        });


        //start the unstarted threads
        platformThread1.start();
        platformThread3.start();
        virtualThread3.start();

        //wait for threads to finish
        try {
            platformThread1.join();
            platformThread2.join();
            platformThread3.join();
            virtualThread1.join();
            virtualThread2.join();
            virtualThread3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}

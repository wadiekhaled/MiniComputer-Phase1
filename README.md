# MiniComputer Phase 2

MiniComputer is a Java console simulator. It lets you configure a computer, manage RAM and storage, replace hardware, and connect a printer or keyboard.

## Run in NetBeans

Use JDK 17 or later. In Apache NetBeans, choose **File → Open Project**, select the folder containing `pom.xml`, then choose **Run Project**. Type your answers in the Output panel and press Enter.

You can also build with `mvn package` and run with `java -jar target/minicomputer-1.0.jar`.

## Class diagram

![Phase 2 UML class diagram](docs/phase2-uml.svg)

`Computer` has one CPU, one RAM module and one storage device. The abstract class `Storage` keeps the common name, capacity and usage fields. `HDD` and `SSD` extend it and override `read` and `write` with different simulated speeds. The menu calls the same methods on a `Storage` reference, and Java runs the version for the installed drive.

`Printer` and `Keyboard` implement the `Connectable` interface. `Computer` uses an `ArrayList<Connectable>` for connected devices. Calling `connect()` through the interface gives a different message for each device.

RAM is measured in MB and storage in GB. Reads leave the amount of stored data unchanged. Replacing RAM or storage installs an empty component.

## Demo

1. Create a computer with a 4-core, 3200 MHz CPU, 2048 MB of RAM and a 256 GB HDD (storage type 1). Try a negative RAM capacity first to show that the setup asks for a valid number.
2. Power it on (1), check the status (3) and display its specs (4).
3. Allocate 512 MB (6) and check that 1536 MB remains (5). Try allocating 2000 MB to show that an oversized request is rejected.
4. Release 256 MB (7) and check that 256 MB is still in use (5).
5. Write 20 GB to the HDD (9), read 5 GB (11), remove 5 GB (10), and check that 15 GB is still stored (8).
6. Connect the printer and keyboard (15), list both (17), and disconnect the printer (16). List the devices again (17).
7. Try replacing the storage while the computer is on (12). The upgrade is refused. Shut down (2), then install a 512 GB SSD (12), 4096 MB of RAM (13), and an 8-core CPU (14).
8. Power on (1) and display the new specifications (4). Write 20 GB (9) and read 5 GB (11) on the SSD. Compare the reported speeds with the HDD. Shut down (2) and exit (0).

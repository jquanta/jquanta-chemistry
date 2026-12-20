# Getting started

**You have a computer, but no Java yet. After this page, your first program runs.**

Most of the time you are waiting for downloads. You do this only once. Are you not allowed to install programs on your computer? Then ask somebody who is.

## Step 1: install IntelliJ IDEA

IntelliJ IDEA is the program in which you write and run Java. It is free, and works on Windows, Mac and Linux.

1. Go to the [download page of IntelliJ IDEA](https://www.jetbrains.com/idea/download/) and download it.
2. Install it and start it.

It may offer you a trial of *Ultimate*. You don't need that: everything on this website works with the free part.

## Step 2: download Van 't Hoff Chemistry

1. Download [this repository](https://github.com/markhm/vant-hoff-chemistry) as a zip file, or clone it with Git.
2. Unzip it. On Windows, click it with the right mouse button and choose **Extract All**. On a Mac, double-click it.
3. Put the folder in a place where you can find it again, such as your documents.

## Step 3: open it

1. In IntelliJ IDEA, click **Open**. Is there already a project on your screen? Then use the menu: **File > Open**.
2. Choose the whole folder: the one with `exercises`, `lib` and `pom.xml` in it. Don't open only `exercises`, because it needs the library in `lib`.
3. IntelliJ asks if you trust this project. Choose **Trust Project**. Otherwise, you can only read it.
4. Wait. IntelliJ now downloads DJUnits and JFreeChart, which we need.

## Step 4: get Java

You need Java 25 or newer. IntelliJ can download it for you.

1. Go to **File > Project Structure**, and click **Project** on the left.
2. Look at **SDK**. Does it say 25 or higher? Then you are finished with this step.
3. Otherwise, open that list and choose **Download JDK**.
4. Choose version 25. If you can't choose, take Eclipse Temurin.
5. Click **Download**, and then **OK**.

## Step 5: run your first program

1. Press the **Shift** key twice, quickly.
2. Type `EverydayChemistry` and press Enter.
3. Click the green triangle next to `main`, and choose **Run**.

You see lines such as the mass of water, the carbon dioxide from burning petrol, and the voltage of a zinc-copper cell. A window with a chart opens as well. Close it when you have seen it.

It works! Now change something. Use 2 liters of gas instead of 1, and run it again.

## It doesn't work

<details>
<summary>There is no green triangle</summary>

Probably, IntelliJ doesn't see that this is a Java project. Close it with **File > Close Project**, and do step 3 again. Take care that you choose the whole folder, with `exercises`, `lib` and `pom.xml` in it.

</details>

<details>
<summary>It says: release version 25 not supported</summary>

Your Java is too old. Do step 4 again.

</details>

<details>
<summary>Many words are red, such as Mass and Formula</summary>

DJUnits or the library is not there yet. Check that you are online, then click with the right mouse button on `pom.xml` and choose **Maven > Reload Project**.

</details>

**Next:** [What are you made of?](../exercises/docs/level-1/1_what_are_you_made_of/what_are_you_made_of.md), the first exercise.

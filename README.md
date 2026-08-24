Name: Maitri Patel
En.no: 25172012060
Class: CE-IOT-I

# Practical 4 – Android Alarm Application Using Service and BroadcastReceiver

## Aim

To create an Android Alarm application using **Service** and **BroadcastReceiver** to schedule and trigger alarms at a specified time.

---

## Objective

The application demonstrates how to:

1. Create an `AlarmBroadcastReceiver` class.
2. Create an `AlarmService` class.
3. Schedule alarms using `AlarmManager`.
4. Trigger an alarm using `BroadcastReceiver`.
5. Run alarm-related operations using a `Service`.
6. Play an alarm sound using `MediaPlayer`.
7. Request the `SCHEDULE_EXACT_ALARM` permission.
8. Use Android UI components to select and display alarm time.

---

## Technologies Used

* **Language:** Kotlin
* **UI:** XML
* **IDE:** Android Studio
* **Platform:** Android
* **Components:** Service, BroadcastReceiver, AlarmManager

---

## Application Components

### 1. AlarmBroadcastReceiver

`AlarmBroadcastReceiver` is responsible for receiving the broadcast when the scheduled alarm time is reached.

When the alarm is triggered, the BroadcastReceiver starts the `AlarmService`.

Example flow:

```text
AlarmManager
     ↓
PendingIntent
     ↓
AlarmBroadcastReceiver
     ↓
AlarmService
     ↓
Alarm Sound
```

---

### 2. AlarmService

The `AlarmService` handles the alarm after it has been triggered.

The service can:

* Start the alarm sound.
* Use `MediaPlayer` to play audio.
* Continue the alarm operation independently of the Activity.
* Stop the alarm service when required.

The following methods are used:

```kotlin
startService()
stopService()
```

---

## Scheduling an Alarm

The application uses Android's `AlarmManager` to schedule an alarm.

A `PendingIntent` is created to specify the BroadcastReceiver that should be triggered when the alarm time is reached.

The application uses:

* `AlarmManager`
* `PendingIntent`
* `Calendar`
* `getSystemService()`

---

## Exact Alarm Permission

The following permission is added to the `AndroidManifest.xml`:

```xml
<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM" />
```

This permission allows the application to schedule exact alarms where required by the Android version and device configuration.

---

## Time Selection

The application uses a `TimePickerDialog` to allow the user to select the desired alarm time.

The selected hour and minute are stored and used to create the alarm time using the `Calendar` class.

Example:

```text
-----------------------------------
|          Alarm App              |
|                                 |
|        Current Time             |
|                                 |
|       [ Select Time ]            |
|                                 |
|        10 : 30 AM               |
|                                 |
|        [ Set Alarm ]             |
-----------------------------------
```

---

## TextClock

`TextClock` is used to display the current device time in the application.

It automatically updates the displayed time according to the device clock.

---

## Calendar Class

The `Calendar` class is used to calculate and store the alarm's scheduled date and time.

It helps set:

* Hour
* Minute
* Day
* Month
* Year

The resulting time is then passed to `AlarmManager`.

---

## SimpleDateFormat

`SimpleDateFormat` is used to format the selected or scheduled time into a readable format.

For example:

```text
10:30 AM
```

---

## PendingIntent

`PendingIntent` allows the Android system to execute a specified Intent at a later time.

In this practical, it is associated with the `AlarmBroadcastReceiver` so that the receiver can be triggered when the scheduled alarm time occurs.

---

## AlarmManager

`AlarmManager` is used to schedule an operation at a specific time.

The basic flow is:

```text
User selects alarm time
        ↓
Calendar creates scheduled time
        ↓
PendingIntent created
        ↓
AlarmManager schedules alarm
        ↓
Alarm time is reached
        ↓
BroadcastReceiver receives broadcast
        ↓
Service starts
        ↓
MediaPlayer plays alarm sound
```

---

## BroadcastReceiver

A `BroadcastReceiver` is an Android component that receives broadcast messages from the system or applications.

In this application, `AlarmBroadcastReceiver` receives the broadcast generated when the alarm is triggered.

---

## Service

A `Service` is an Android component used for operations that can continue without directly interacting with the application's UI.

The `AlarmService` is responsible for handling the alarm sound after the alarm is triggered.

---

## Passing Data Using Intent

The practical demonstrates passing data between Android components using:

### `putStringExtra()`

Used to attach a String value to an Intent.

```kotlin
intent.putStringExtra("alarmTime", "10:30 AM")
```

### `getStringExtra()`

Used to retrieve the String value from an Intent.

```kotlin
val alarmTime = intent.getStringExtra("alarmTime")
```

---

## sendBroadcast()

`sendBroadcast()` is used to send a broadcast Intent that can be received by a registered `BroadcastReceiver`.

Example:

```kotlin
sendBroadcast(intent)
```

---

## MediaPlayer

`MediaPlayer` is used to play the alarm sound when the alarm is triggered.

The alarm sound can be started when the `AlarmService` begins and stopped when the user dismisses the alarm.

---

## MaterialCardView

`MaterialCardView` is used to create visually structured cards in the application's UI.

It can be used to display information such as:

* Current time
* Alarm time
* Alarm status
* Alarm controls

---

## Important Classes and Methods

| Class / Method       | Purpose                           |
| -------------------- | --------------------------------- |
| `BroadcastReceiver`  | Receives broadcast messages       |
| `Service`            | Performs background operations    |
| `AlarmManager`       | Schedules alarms                  |
| `PendingIntent`      | Allows an Intent to execute later |
| `Calendar`           | Handles date and time             |
| `TextClock`          | Displays current time             |
| `TimePickerDialog`   | Allows the user to select time    |
| `SimpleDateFormat`   | Formats date and time             |
| `MediaPlayer`        | Plays alarm sound                 |
| `getSystemService()` | Accesses Android system services  |
| `sendBroadcast()`    | Sends a broadcast                 |
| `startService()`     | Starts a Service                  |
| `stopService()`      | Stops a Service                   |
| `putStringExtra()`   | Adds String data to Intent        |
| `getStringExtra()`   | Retrieves String data from Intent |
| `MaterialCardView`   | Creates Material Design cards     |

---

## Concepts Studied

* Android Service
* BroadcastReceiver
* AlarmManager
* PendingIntent
* Exact Alarms
* `SCHEDULE_EXACT_ALARM` Permission
* TextClock
* TimePickerDialog
* Calendar
* SimpleDateFormat
* MediaPlayer
* Intent
* `putStringExtra()`
* `getStringExtra()`
* `sendBroadcast()`
* `startService()`
* `stopService()`
* `getSystemService()`
* MaterialCardView

---

## Expected Output

The application allows the user to:

1. View the current time.
2. Select an alarm time using `TimePickerDialog`.
3. Set the alarm.
4. Schedule the alarm using `AlarmManager`.
5. Trigger `AlarmBroadcastReceiver` at the scheduled time.
6. Start `AlarmService`.
7. Play an alarm sound using `MediaPlayer`.

Example:

```text
User selects 10:30 AM
        ↓
Alarm scheduled
        ↓
10:30 AM reached
        ↓
AlarmBroadcastReceiver triggered
        ↓
AlarmService started
        ↓
Alarm sound played
```

<img width="317" height="713" alt="Screenshot 2026-08-25 004612" src="https://github.com/user-attachments/assets/763a22a7-4be6-4b77-8134-14980ef0eb46" />


<img width="313" height="697" alt="image" src="https://github.com/user-attachments/assets/73776fe4-c46c-4d78-8ef1-5e95098ab2cf" />

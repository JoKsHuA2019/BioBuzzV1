# BioBuzz shooter tuning

Run **TeamCode** from Android Studio to install the Robot Controller app with
FTC Dashboard. Connect to the Control Hub Wi-Fi and open
[FTC Dashboard](http://192.168.43.1:8080/dash). If your controller page uses
a different address, open `/dash` on that same host and port.

Edit [Storage.java](../Storage/Storage.java) to keep new shooter gains, starting
speed, or hood positions across app restarts. Hood positions use whole percentages.

## BioBuzz Shooter Tuning

1. Select **INIT**. The motor stays off. In **Configuration → BioBuzzShooter**,
   change `targetTicksPerSecond` from 600 to 800 and save. Check that **Target
   ticks/s** on the Driver Station and in Dashboard telemetry both show 800.
   Save your intended speed before **START**. Changes persist until the app restarts.
2. **START spins the shooter automatically.** PIDF can request full power.
   Compare target and measured ticks/s while changing `P`, `I`, `D`, `kV`, or
   `kS` one at a time. Set the target to zero to coast.
3. Press **B** on Gamepad 1 or **STOP** to end the OpMode.

## BioBuzz Hood Tuning

The independent `hood` servo starts at 0.75. Tap Gamepad 1 D-pad up or down
once per 0.01 step. The Driver Station shows the commanded position.

| D-pad | Limit | Physical hood | Ball trajectory |
| --- | --- | --- | --- |
| Up (+0.01) | 0.80 | Lowest | Higher arc |
| Down (−0.01) | 0.45 | Highest | Lower arc |

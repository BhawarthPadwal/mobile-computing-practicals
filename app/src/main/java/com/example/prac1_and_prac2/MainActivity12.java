package com.example.prac1_and_prac2;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity12 extends AppCompatActivity {

    Switch wifiiii, bluetooot;
    WifiManager wifiManager;
    BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

    // ActivityResultLauncher for requesting Bluetooth permissions
    private final ActivityResultLauncher<String[]> requestBluetoothPermissionsLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), result -> {
                Boolean bluetoothConnectGranted = result.getOrDefault(Manifest.permission.BLUETOOTH_CONNECT, false);
                Boolean bluetoothScanGranted = result.getOrDefault(Manifest.permission.BLUETOOTH_SCAN, false); // Optional but good practice

                if (Boolean.TRUE.equals(bluetoothConnectGranted)) {
                    // Permission granted, proceed with Bluetooth operations
                    enableOrDisableBluetooth(bluetooot.isChecked());
                } else {
                    // Permission denied
                    Toast.makeText(this, "Bluetooth permission denied. Cannot control Bluetooth.", Toast.LENGTH_LONG).show();
                    bluetooot.setChecked(false); // Revert switch state if permission denied
                }
            });

    // ActivityResultLauncher for enabling Bluetooth
    private final ActivityResultLauncher<Intent> requestEnableBluetoothLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK) {
                    Toast.makeText(getApplicationContext(), "Bluetooth Turned ON", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Bluetooth enabling cancelled", Toast.LENGTH_SHORT).show();
                    bluetooot.setChecked(false); // Revert switch state
                }
            });


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main12);

        wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);

        wifiiii = findViewById(R.id.switch1);
        wifiiii.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            // You might need ACCESS_FINE_LOCATION or ACCESS_COARSE_LOCATION for Wi-Fi scanning
            // on some Android versions if you intend to get scan results.
            // For just enabling/disabling, CHANGE_WIFI_STATE should suffice for most cases.
            @RequiresPermission(allOf = {Manifest.permission.CHANGE_WIFI_STATE, Manifest.permission.ACCESS_WIFI_STATE})
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    // On Android Q (API 29) and above, setWifiEnabled is deprecated and apps cannot directly enable/disable Wi-Fi.
                    // You should guide the user to system settings.
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        Toast.makeText(MainActivity12.this, "Please enable Wi-Fi from System Settings", Toast.LENGTH_LONG).show();
                        Intent panelIntent = new Intent(android.provider.Settings.Panel.ACTION_WIFI);
                        startActivity(panelIntent);
                        // You might want to revert the switch state or check current state after returning
                        // as the user might not have enabled it.
                        // wifiiii.setChecked(wifiManager.isWifiEnabled());
                    } else {
                        wifiManager.setWifiEnabled(true);
                        Toast.makeText(MainActivity12.this, "WIFI ON", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                        Toast.makeText(MainActivity12.this, "Please disable Wi-Fi from System Settings", Toast.LENGTH_LONG).show();
                        Intent panelIntent = new Intent(android.provider.Settings.Panel.ACTION_WIFI);
                        startActivity(panelIntent);
                        // wifiiii.setChecked(wifiManager.isWifiEnabled());
                    } else {
                        wifiManager.setWifiEnabled(false);
                        Toast.makeText(MainActivity12.this, "WIFI Off", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });

        bluetooot = findViewById(R.id.switch3);
        bluetooot.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                handleBluetoothSwitch(isChecked);
            }
        });
    }

    private void handleBluetoothSwitch(boolean isChecked) {
        if (bluetoothAdapter == null) {
            Toast.makeText(getApplicationContext(), "Bluetooth not supported", Toast.LENGTH_SHORT).show();
            bluetooot.setChecked(false); // Revert switch if not supported
            return;
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) { // Android 12 and above
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
                enableOrDisableBluetooth(isChecked);
            } else {
                // Request BLUETOOTH_CONNECT permission
                requestBluetoothPermissionsLauncher.launch(new String[]{Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_SCAN});
                // The actual enable/disable will happen in the ActivityResultLauncher callback
            }
        } else { // Below Android 12
            // For older versions, BLUETOOTH and BLUETOOTH_ADMIN are usually granted at install time
            // if declared in the manifest. However, direct enable/disable might still fail silently
            // or require user interaction via ACTION_REQUEST_ENABLE.
            enableOrDisableBluetooth(isChecked);
        }
    }


    // This method might still require BLUETOOTH_CONNECT permission check before calling on Android 12+
    // The @RequiresPermission is a lint check, not a runtime enforcement for this specific call.
    // The runtime check is done in handleBluetoothSwitch.
    @RequiresPermission(Manifest.permission.BLUETOOTH_CONNECT)
    private void enableOrDisableBluetooth(boolean enable) {
        if (bluetoothAdapter == null) { // Should have been checked earlier, but good for safety
            Toast.makeText(getApplicationContext(), "Bluetooth not supported", Toast.LENGTH_SHORT).show();
            return;
        }

        if (enable) {
            if (!bluetoothAdapter.isEnabled()) {
                // For Android 12+, BLUETOOTH_CONNECT is needed for ACTION_REQUEST_ENABLE too
                if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
                        ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
                    Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                    requestEnableBluetoothLauncher.launch(enableBtIntent);
                    // Toast is shown in the ActivityResultLauncher callback for a better UX
                } else {
                    Toast.makeText(getApplicationContext(), "Bluetooth connect permission needed to enable Bluetooth.", Toast.LENGTH_LONG).show();
                    bluetooot.setChecked(false); // Revert switch state
                }
            } else {
                Toast.makeText(getApplicationContext(), "Bluetooth is already ON", Toast.LENGTH_SHORT).show();
            }
        } else { // Disable Bluetooth
            // BLUETOOTH_CONNECT is required to disable Bluetooth programmatically since Android 12
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED) {
                if (bluetoothAdapter.isEnabled()) { // Check if it's actually enabled before trying to disable
                    bluetoothAdapter.disable(); // This is a deprecated method.
                    Toast.makeText(getApplicationContext(), "Bluetooth Turned Off", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(getApplicationContext(), "Bluetooth is already OFF", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(getApplicationContext(), "Bluetooth connect permission needed to disable Bluetooth.", Toast.LENGTH_LONG).show();
                bluetooot.setChecked(true); // Revert switch state as we can't disable
            }
        }
    }


    // Deprecated method, using ActivityResultLauncher instead
    // @Override
    // protected void onActivityResult(int requestCode, int resultCode, Intent data) {
    //    super.onActivityResult(requestCode, resultCode, data);
    //    if (requestCode == 0) { // Corresponds to startActivityForResult(enableBtIntent, 0);
    //        if (resultCode == RESULT_OK) {
    //            Toast.makeText(getApplicationContext(), "Bluetooth Turned ON", Toast.LENGTH_SHORT).show();
    //        } else {
    //            Toast.makeText(getApplicationContext(), "Bluetooth enabling cancelled", Toast.LENGTH_SHORT).show();
    //            bluetooot.setChecked(false); // Revert switch state if user cancelled
    //        }
    //    }
    // }

    // It's good practice to also handle the case where the user grants/denies permission
    // via system settings while your app is in the background. You can check permissions
    // in onResume() for example.
}

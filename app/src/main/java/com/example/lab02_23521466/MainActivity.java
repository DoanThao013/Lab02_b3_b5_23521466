package com.example.lab02_23521466;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioGroup;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName;
    RadioGroup rgType;
    Button btnAdd;
    ListView lvEmployee;

    ArrayList<Employee> employees;
    ArrayAdapter<Employee> adapter;
    Employee employee;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Ánh xạ
        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        rgType = findViewById(R.id.rgType);
        btnAdd = findViewById(R.id.btnAdd);
        lvEmployee = findViewById(R.id.lvEmployee);

        employees = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, employees);
        lvEmployee.setAdapter(adapter);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addNewEmployee();
            }
        });
    }

    public void addNewEmployee() {
        int radId = rgType.getCheckedRadioButtonId();
        String id = etId.getText().toString();
        String name = etName.getText().toString();

        if (radId == R.id.rd_chinhthuc) {
            // tạo instance là FullTime
            employee = new EmployeeFullTime();
        } else {
            // tạo instance là PartTime
            employee = new EmployeePartTime();
        }

        employee.setID(id);
        employee.setName(name);

        employees.add(employee);
        adapter.notifyDataSetChanged();

        etId.setText("");
        etName.setText("");
        rgType.clearCheck();
    }
}

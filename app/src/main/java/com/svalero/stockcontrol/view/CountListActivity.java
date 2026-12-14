package com.svalero.stockcontrol.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.svalero.stockcontrol.R;
import com.svalero.stockcontrol.adapter.CountAdapter;
import com.svalero.stockcontrol.contract.CountListContract;
import com.svalero.stockcontrol.domain.InventoryCount;
import com.svalero.stockcontrol.presenter.CountListPresenter;

import java.util.ArrayList;
import java.util.List;

public class CountListActivity extends AppCompatActivity implements CountListContract.View {

    private CountAdapter countAdapter;
    private CountListPresenter presenter;
    private TextView tvEmpty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_count_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvEmpty = findViewById(R.id.tv_empty);
        RecyclerView recyclerView = findViewById(R.id.count_list);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        countAdapter = new CountAdapter(new ArrayList<>());
        recyclerView.setAdapter(countAdapter);

        presenter = new CountListPresenter(this, this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.loadCounts();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.actionbar_count_list, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            startActivity(new Intent(this, CountFormActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    public void listCounts(List<InventoryCount> counts) {
        countAdapter.setCounts(counts);
        // Show a message instead of an empty screen when there are no counts
        tvEmpty.setVisibility(counts.isEmpty() ? View.VISIBLE : View.GONE);
    }
}

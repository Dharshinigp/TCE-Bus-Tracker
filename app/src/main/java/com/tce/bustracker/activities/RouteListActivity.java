package com.tce.bustracker.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tce.bustracker.R;
import com.tce.bustracker.models.Route;
import com.tce.bustracker.utils.DatabaseHelper;
import java.util.List;

public class RouteListActivity extends AppCompatActivity {

    private ListView routeListView;
    private List<Route> routeList;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_list);

        db = new DatabaseHelper(this);
        routeListView = findViewById(R.id.routeListView);
        
        // Fetch data from SQLite
        routeList = db.getAllRoutes();

        ArrayAdapter<Route> adapter = new ArrayAdapter<Route>(this, R.layout.list_item_route, routeList) {
            @NonNull
            @Override
            public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item_route, parent, false);
                }
                Route route = getItem(position);
                TextView tvRouteName = convertView.findViewById(R.id.tvRouteName);
                TextView tvStopsCount = convertView.findViewById(R.id.tvStopsCount);
                
                if (route != null) {
                    tvRouteName.setText(route.getName());
                    tvStopsCount.setText(route.getStopsCount() + " Stops - " + route.getDistance());
                }
                
                return convertView;
            }
        };

        routeListView.setAdapter(adapter);
        routeListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Route selectedRoute = routeList.get(position);
                Intent intent = new Intent(RouteListActivity.this, RouteMapActivity.class);
                intent.putExtra("routeName", selectedRoute.getName());
                intent.putExtra("stopsCount", String.valueOf(selectedRoute.getStopsCount()));
                intent.putExtra("distance", selectedRoute.getDistance());
                startActivity(intent);
            }
        });
    }
}
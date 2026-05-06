package com.example.demo.Service;


import com.example.demo.Entity.Mock;
import com.example.demo.Exception.PriceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MockService {

    private List<Mock> rides = Arrays.asList(
            new Mock(1, 200, true, 60),
            new Mock(2, 150, false, 40),
            new Mock(3, 300, true, 80)
    );

    public List<Mock> getSurgeRides() {

        List<Mock> MockList = rides.stream()
                .filter(r -> r.isPeakTime() && r.getDemand() > 50)
                .map(r -> {
                    r.setFare(r.getFare() * 0.25);
                    return r;
                })
                .collect(Collectors.toList());

        if (MockList.isEmpty()) {
            throw new PriceNotFoundException("No rides available");
        }

        return MockList;
    }
}
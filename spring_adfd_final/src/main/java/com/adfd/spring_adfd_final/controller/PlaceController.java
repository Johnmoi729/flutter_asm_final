package com.adfd.spring_adfd_final.controller;

import com.adfd.spring_adfd_final.model.Place;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PlaceController {

    @GetMapping("/getAllPlace")
    public List<Place> getAllPlace() {
        List<Place> places = new ArrayList<>();

        places.add(new Place(1L, "Hoi An",
            "https://images.unsplash.com/photo-1583417319070-4a69db38a482?w=400",
            4.0, false));
        places.add(new Place(2L, "Sai Gon",
            "https://images.unsplash.com/photo-1583417267826-aebc4d1542e1?w=400",
            4.9, true));
        places.add(new Place(3L, "Da Nang",
            "https://images.unsplash.com/photo-1559592413-7cec4d0cae2b?w=400",
            4.5, false));
        places.add(new Place(4L, "Ha Noi",
            "https://images.unsplash.com/photo-1509870449717-b8e2e5d868a7?w=400",
            4.7, true));

        return places;
    }
}

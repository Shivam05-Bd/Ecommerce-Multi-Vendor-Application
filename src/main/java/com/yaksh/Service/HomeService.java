package com.yaksh.Service;

import com.yaksh.model.Home;
import com.yaksh.model.HomeCategory;

import java.util.List;

public interface HomeService {
    public Home createHomePageData(List<HomeCategory>allCategories);
}

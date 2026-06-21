package org.example.weather.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sys{
    public Integer type;
    public Integer id;
    public String country;
    public int sunrise;
    public int sunset;
}

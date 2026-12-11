package com.pcas.app;
import java.io.IOException; import java.util.List;
public interface Storage<T>{List<T> load() throws IOException; void save(List<T> items)throws IOException;}
package com.pcas.app;
import java.io.*;import java.nio.file.*;import java.util.*;
/** Generic CSV persistence implementation. */
public class CsvStorage<T> implements Storage<T>{
 private final Path path; private final java.util.function.Function<String,T> parser; private final java.util.function.Function<T,String> serializer; private final String header;
 public CsvStorage(Path path,String header,java.util.function.Function<String,T> parser,java.util.function.Function<T,String> serializer){this.path=path;this.header=header;this.parser=parser;this.serializer=serializer;}
 public List<T> load()throws IOException{List<T>out=new ArrayList<>();if(!Files.exists(path))return out;try(BufferedReader r=Files.newBufferedReader(path)){String line=r.readLine();while((line=r.readLine())!=null)if(!line.isBlank())try{out.add(parser.apply(line));}catch(RuntimeException ignored){}}return out;}
 public void save(List<T>items)throws IOException{Path parent=path.toAbsolutePath().getParent();if(parent!=null)Files.createDirectories(parent);try(BufferedWriter w=Files.newBufferedWriter(path)){w.write(header);w.newLine();for(T item:items){w.write(serializer.apply(item));w.newLine();}}}
}
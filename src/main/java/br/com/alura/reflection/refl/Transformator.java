package br.com.alura.reflection.refl;

public class Transformator {

    public <I, O> transform(I input) {
        Class<?> source = input.getClass();
        Class<?> target = source.forName(source.getName() + "DTO");
    
    }

}

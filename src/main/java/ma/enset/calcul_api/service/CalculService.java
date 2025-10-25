package ma.enset.calcul_api.service;


import org.springframework.stereotype.Service;

@Service
public class CalculService {
    public double somme(double a, double b) {
        return a + b;
    }
}

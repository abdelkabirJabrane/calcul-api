package ma.enset.calcul_api.controller;



import ma.enset.calcul_api.entities.Nombres;
import ma.enset.calcul_api.service.CalculService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/calcul")
public class CalculateurController {
    private final CalculService calculService;

    public CalculateurController(CalculService calculService) {
        this.calculService = calculService;
    }

    @PostMapping("/somme")
    public double somme(@RequestBody Nombres nombres) {
        return calculService.somme(nombres.getA(), nombres.getB());
    }
}

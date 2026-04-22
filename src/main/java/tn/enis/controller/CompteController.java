package tn.enis.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import lombok.RequiredArgsConstructor;
import tn.enis.entity.Compte;
import tn.enis.entity.Client;
import tn.enis.service.CompteService;
import tn.enis.service.ClientService;

@Controller
@RequestMapping("/comptes")
public class CompteController {

	private final CompteService compteService;
	private final ClientService clientService;

	public CompteController(CompteService compteService, ClientService clientService) {
		this.compteService = compteService;
		this.clientService = clientService;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("comptes", compteService.findAll());
		model.addAttribute("clients", clientService.findAll());
		return "comptes";
	}

	@PostMapping("/save")
	public String save(Compte compte, @RequestParam("clientId") Long clientId) {
		Client client = clientService.getById(clientId);
		compte.setClient(client);
		compteService.save(compte);
		return "redirect:/comptes";
	}

	@PostMapping("/delete")
	@ResponseBody
	public String delete(@RequestParam("rib") Integer rib) {
		try {
			compteService.delete(rib);
			return "success";
		} catch (Exception e) {
			throw new RuntimeException("Error deleting compte");
		}
	}

	@ResponseBody
	@GetMapping("/all-json")
	public List<Compte> findAllJson(Model model) {
		return compteService.findAll();
	}

}

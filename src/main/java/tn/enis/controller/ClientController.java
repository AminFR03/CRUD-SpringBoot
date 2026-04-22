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
import tn.enis.entity.Client;
import tn.enis.service.ClientService;

@Controller
@RequestMapping("/clients")
public class ClientController {

	private final ClientService clientService;

	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("clients", clientService.findAll());
		return "clients";
	}

	@PostMapping("/save")
	public String save(Client client) {
		clientService.save(client);
		return "redirect:/clients";
	}

	@PostMapping("/delete")
	@ResponseBody
	public String delete(@RequestParam("id") Long id) {
		try {
			clientService.delete(id);
			return "success";
		} catch (Exception e) {
			throw new RuntimeException("Error deleting client");
		}
	}

	@ResponseBody
	@GetMapping("/all-json")
	public List<Client> findAllJson() {
		return clientService.findAll();
	}

}

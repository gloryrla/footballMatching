package football.footbalmatch.controller;

import football.footbalmatch.domain.Member;
import football.footbalmatch.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @GetMapping("/games")
    public String games(Model model) {
        model.addAttribute("game", gameService.findGames());

        return "games/gameList";
    }

    @GetMapping("/games/new")
    public String createForm() {
        return "games/createGame";
    }

    @PostMapping("/games/new")
    public String create(@ModelAttribute Member member,
                        @RequestParam String title,
                        @RequestParam String location) {
        gameService.createGame(member, title, location);

        return "redirect:/games";
    }

}

    package org.example.ibm_project.controller;

    import lombok.RequiredArgsConstructor;
    import lombok.extern.slf4j.Slf4j;
    import org.example.ibm_project.dto.CommentDto;
    import org.example.ibm_project.dto.TicketDto;
    import org.example.ibm_project.service.CommentService;
    import org.example.ibm_project.service.HuggingFaceService;
    import org.springframework.web.bind.annotation.*;

    import java.util.List;
    import java.util.Map;

    @Slf4j
    @RestController
    @RequiredArgsConstructor
    public class CommentsController {

        private final CommentService commentService;
        private final HuggingFaceService huggingFaceService;

        @GetMapping("/ai/generate")
        public Map generate(@RequestParam(value = "message", defaultValue = "Tell me a joke") String message) {
            return Map.of("generation", huggingFaceService.analyzeComments(message));
        }

        @GetMapping("/comments")
        public List<CommentDto> comments() {
            log.info("comments");
            return commentService.getAllComments();
        }

        @PostMapping("/comments")
        public String comments(@RequestBody CommentDto comment) {
            commentService.saveComment(comment);
            log.info("saved a comment");
            return "comments";
        }

        @GetMapping("/tickets")
        public List<TicketDto> tickets() {
            log.info("tickets");
            return commentService.getAllTickets();
        }

        @GetMapping("/tickets/{ticketId}")
        public String tickets(@PathVariable String ticketId) {
            log.info("received a ticket {}", ticketId);
            return "tickets";
        }
    }


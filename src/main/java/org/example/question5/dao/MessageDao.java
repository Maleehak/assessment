package org.example.question5.dao;

import org.example.question5.model.Message;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MessageDao {

    private final JdbcTemplate jdbcTemplate;

    public MessageDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Message getFirstMessage() {
        List<Message> messages = jdbcTemplate.query("SELECT * FROM message LIMIT 1", (rs, rowNum) -> {
            Message msg = new Message();
            msg.setId(rs.getInt("id"));
            msg.setText(rs.getString("text"));
            return msg;
        });
        return messages.isEmpty() ? null : messages.get(0);
    }
}


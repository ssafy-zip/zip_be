package com.ssafy.BaeAndChoi.email.application;

import com.ssafy.BaeAndChoi.exception.BadRequestException;
import lombok.AllArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class EmailService {

    private final JavaMailSender emailSender;

    /**
     * 아이디 찾기용 메일 발송 메서드
     */
    public void sendFindIdEmail(String toEmail, String userId) {
        String title = "아이디 찾기 안내";
        String text = new StringBuilder()
                .append("안녕하세요!\n\n")
                .append("요청하신 회원님의 아이디는 다음과 같습니다:\n")
                .append(userId)
                .toString();

        SimpleMailMessage message = createEmailForm(toEmail, title, text);
        try {
            emailSender.send(message);
        } catch (RuntimeException e) {
            throw new BadRequestException("메일 전송 실패: " + e.getMessage());
        }
    }

    private SimpleMailMessage createEmailForm(String toEmail,
                                              String title,
                                              String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject(title);
        message.setText(text);
        return message;
    }
}

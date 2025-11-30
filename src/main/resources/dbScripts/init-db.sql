CREATE TABLE users (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       username VARCHAR(255) NOT NULL,
                       email VARCHAR(255),
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE words (
                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                       word VARCHAR(255) NOT NULL,
                       translation TEXT NOT NULL,
                       phonetic VARCHAR(255), -- Optional: pronunciation
                       example_sentence TEXT, -- Optional: context
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


CREATE TABLE user_word_progress (
                                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                    user_id BIGINT NOT NULL,
                                    word_id BIGINT NOT NULL,

    -- Which step of Ebbinghaus are they on? (0, 1, 2, 3...)
                                    stage INT DEFAULT 0,

    -- How easy was the word? (Optional, used for advanced algorithms like SuperMemo)
                                    ease_factor FLOAT DEFAULT 2.5,

    -- When did they last practice this word?
                                    last_reviewed_at TIMESTAMP,

    -- When should this word appear again?
                                    next_review_at TIMESTAMP NOT NULL,

    -- Is the word effectively 'memorized' or archived?
                                    status ENUM('new', 'learning', 'reviewing', 'mastered') DEFAULT 'new',

                                    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    -- Foreign Keys
                                    FOREIGN KEY (user_id) REFERENCES users(id),
                                    FOREIGN KEY (word_id) REFERENCES words(id),

    -- INDEX for performance:
    -- We will frequently query "Give me words due before NOW"
                                    INDEX idx_next_review (user_id, next_review_at)
);
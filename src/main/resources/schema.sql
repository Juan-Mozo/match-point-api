DROP TABLE IF EXISTS "match_sets";
DROP TABLE IF EXISTS "match_players";
DROP TABLE IF EXISTS "matches";
DROP TABLE IF EXISTS "players";
DROP TABLE IF EXISTS "users";

CREATE TABLE "users" (
    "id" bigint GENERATED ALWAYS AS IDENTITY,
    "username" varchar(32) NOT NULL UNIQUE,
    "email" varchar(255) NOT NULL UNIQUE,
    "password_hash" varchar(255) NOT NULL,
    "created_at" timestamp with time zone NOT NULL DEFAULT now(),
    CONSTRAINT "users.pkey" PRIMARY KEY ("id")
);

CREATE TABLE "players" (
    "id" bigint GENERATED ALWAYS AS IDENTITY,
    "user_id" bigint NOT NULL,
    "name" varchar(32) NOT NULL,
    CONSTRAINT "players.pkey" PRIMARY KEY ("id"),
    CONSTRAINT "fk_players_user_id" FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE "matches" (
    "id" bigint GENERATED ALWAYS AS IDENTITY,
    "user_id" bigint NOT NULL,
    -- "played_at" timestamptz NOT NULL,
    "played_at" timestamp with time zone NOT NULL,
    "duration_seconds" integer NOT NULL,
    "court_name" varchar(64),
    "winner_team" integer CHECK (winner_team IN (1, 2)),
    CONSTRAINT "matches.pkey" PRIMARY KEY ("id"),
    CONSTRAINT "fk_matches_user_id" FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE "match_players" (
    "match_id" bigint NOT NULL,
    "player_id" bigint NOT NULL,
    "team" integer NOT NULL CHECK (team IN (1, 2)),
    CONSTRAINT "match_players.pkey" PRIMARY KEY ("match_id", "player_id"),
    CONSTRAINT "fk_match_players_match_id" FOREIGN KEY (match_id) REFERENCES matches(id),
    CONSTRAINT "fk_match_players_player_id" FOREIGN KEY (player_id) REFERENCES players(id)
);

CREATE TABLE "match_sets" (
    "id" bigint GENERATED ALWAYS AS IDENTITY,
    "match_id" bigint NOT NULL,
    "set_number" integer NOT NULL CHECK (set_number BETWEEN 1 AND 3),
    "team1_score" integer NOT NULL CHECK (team1_score <= 7),
    "team2_score" integer NOT NULL CHECK (team2_score <= 7),
    CONSTRAINT "match_sets.pkey" PRIMARY KEY ("id"),
    CONSTRAINT "fk_match_set_match_id" FOREIGN KEY (match_id) REFERENCES matches(id)
);

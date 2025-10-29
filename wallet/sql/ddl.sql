CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE SCHEMA IF NOT EXISTS finance;
CREATE SCHEMA IF NOT EXISTS config_company;


CREATE TYPE "transaction_type" AS ENUM (
  'recharge',
  'debit_ticket',
  'debit_snack',
  'debit_ad',
  'debit_ad_block',
  'debit_cinema',
  'other'
);

CREATE TYPE "owner_type" AS ENUM (
  'user',
  'cinema'
);

CREATE TYPE "type_cost" AS ENUM (
  'COST_PER_DAY_CINEMA',
  'AD_BLOCK'
);

CREATE TABLE "finance"."wallet" (
  id UUID PRIMARY KEY DEFAULT (uuid_generate_v4()),
  owner_type owner_type NOT NULL,
  owner_id UUID NOT NULL,
  balance DECIMAL(10,2) DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

CREATE TABLE "finance"."transaction" (
  id UUID PRIMARY KEY DEFAULT (uuid_generate_v4()),
  wallet_id UUID,
  amount DECIMAL(10,2) NOT NULL,
  transaction_type transaction_type NOT NULL,
  description TEXT,
  transaction_date TIMESTAMP NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

CREATE TABLE "config_company"."global_cost" (
  id UUID PRIMARY KEY DEFAULT (uuid_generate_v4()),
  type_cost type_cost NOT NULL,
  cost DECIMAL(10,2),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP
);

CREATE UNIQUE INDEX ON "finance"."wallet" ("owner_type", "owner_id");
ALTER TABLE "finance"."transaction" ADD FOREIGN KEY ("wallet_id") REFERENCES "finance"."wallet" ("id");


CREATE TABLE "finance"."cinema_payment"
(
    id         UUID PRIMARY KEY DEFAULT (uuid_generate_v4()),
    cinema_id  UUID           NOT NULL,
    days       INTEGER        NOT NULL,
    start_date DATE           NOT NULL,
    end_date   DATE           NOT NULL,
    price_paid DECIMAL(10, 2) NOT NULL,
    created_at TIMESTAMP        DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);
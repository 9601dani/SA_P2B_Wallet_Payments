CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE SCHEMA IF NOT EXISTS finance;
CREATE SCHEMA IF NOT EXISTS config_company;


CREATE TYPE "transaction_type" AS ENUM (
  'recharge',
  'debit_ticket',
  'debit_snack',
  'debit_ad',
  'debit_ad_block',
  'other'
);

CREATE TYPE "owner_type" AS ENUM (
  'user',
  'cinema'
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
  cost_per_day_cinema DECIMAL(10,2)
);

CREATE UNIQUE INDEX ON "finance"."wallet" ("owner_type", "owner_id");
ALTER TABLE "finance"."transaction" ADD FOREIGN KEY ("wallet_id") REFERENCES "finance"."wallet" ("id");

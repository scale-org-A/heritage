# Teammate Integration — 2026-08-26

## Sources

- Current: `D:\PythonCode\heritage-platform`
- Teammate: `D:\PythonCode\heritage-platform\project0810fyxcx-integration-inherit-to-dev\project0810fyxcx-integration-inherit-to-dev`

The roots were identified from `backend-clean/pom.xml` and `client_code/package.json`.
Excluded from review and migration: `.git`, IDE files, `target`, `node_modules`, `dist`, `unpackage`, logs, temporary/recovery directories, binaries, and local/dev configuration files.

## Diff classification and strategy

| Path / scope | Current modified | Teammate modified | Ownership | Strategy |
| --- | --- | --- | --- | --- |
| `backend-clean/yudao-module-marketplace-biz/**` | yes | yes | MARKETPLACE_OWNED | KEEP_CURRENT |
| `backend-clean/yudao-module-mall/yudao-module-product/**` | yes | yes | MARKETPLACE_OWNED | KEEP_CURRENT |
| `backend-clean/yudao-module-mall/yudao-module-trade/**` | yes | yes | MARKETPLACE_OWNED | KEEP_CURRENT (Cart-only) |
| `client_code/pages/shop/**`, Cart, Address and order pages | yes | yes | MARKETPLACE_OWNED | KEEP_CURRENT |
| `admin-web/**` | yes | absent from teammate root | MARKETPLACE_OWNED | KEEP_CURRENT |
| `backend-clean/yudao-module-heritage/**` | absent | 41 main Java files + POM | TEAMMATE_OWNED | TAKE_TEAMMATE, except admin deletion controller |
| `backend-clean/yudao-module-inherit/**` | absent | 62 main Java files + POM | TEAMMATE_OWNED | TAKE_TEAMMATE, excluding admin controllers |
| `client_code/pages/service/detail.vue` | absent | present | TEAMMATE_OWNED | TAKE_TEAMMATE |
| `client_code/pages/cooperation/index.vue` | absent | present | TEAMMATE_OWNED | TAKE_TEAMMATE |
| `client_code/pages/cooperation/apply.vue` | absent | present | TEAMMATE_OWNED | TAKE_TEAMMATE |
| `client_code/pages/profile/service-bookings.vue` | present | present | TEAMMATE_OWNED | TAKE_TEAMMATE (file-level UTF-8 migration) |
| `client_code/pages/inheritor/detail.vue` | routed file missing | present | TEAMMATE_OWNED | TAKE_TEAMMATE |
| `client_code/common/request/heritage-ecosystem.js` | absent | present | TEAMMATE_OWNED | TAKE_TEAMMATE |
| `backend-clean/pom.xml` | yes | yes | SHARED | MANUAL_MERGE: add only the two new reactor modules |
| `backend-clean/yudao-server/pom.xml` | yes | yes | SHARED | MANUAL_MERGE: add only the two new module dependencies; retain local fixture test dependency |
| `client_code/pages.json` | yes | yes | SHARED | MANUAL_MERGE: add only five non-marketplace page registrations |
| `client_code/common/request/api.js` | yes | yes | SHARED | MANUAL_MERGE: append inheritor APIs while retaining existing request/token behavior |
| `SQL/**` in teammate source | independent SQL files | independent SQL files | SHARED_DATABASE | TEAM_SQL_REQUIRED — inspect only; do not execute |

## Actual migration

- Added the Maven reactor/server dependencies for `yudao-module-heritage` and `yudao-module-inherit`.
- Migrated 40 Heritage main-source files and 62 Inherit main-source/VO files with UTF-8 preservation.
- Did **not** migrate `HeritageAdminController` or Inherit admin controllers: their administrative destructive endpoints require a separate security review and explicit approval.
- Added the non-marketplace mini-program request layer and service/cooperation/inheritor routes. Existing shop, cart, address and order pages remain current-owned.

## Protected Marketplace baseline

The following remained untouched during this integration:

- Marketplace Merchant, Shop, Product Relation, Platform Order and Merchant Order code.
- Frozen order state transitions, stock reserve/recovery, price/address snapshots and Admin order filters.
- Mall SPU/SKU/category/status/detail/stock code.
- Cart-only Trade code.
- Admin Marketplace pages and local runtime configuration.

## SQL review only

The teammate root contains `heritage_ecosystem_migration.sql`, `inherit_migration.sql`, demo/cleanup scripts, `heritage_ruoyi.sql` and `123.sql`.

None were executed, copied into active migrations, or used to alter the local database. Schema/entity compatibility remains `TEAM_SQL_REQUIRED` until a dedicated SQL review and manual execution approval.

## Validation

- `mvn -gs .mvn/settings.xml -B -pl yudao-module-inherit,yudao-module-heritage -am compile -Dmaven.test.skip=true`: PASS
- `mvn -gs .mvn/settings.xml -B -pl yudao-server -am compile -Dmaven.test.skip=true`: PASS
- `npm run build:mp-weixin`: PASS

Runtime smoke was not run because the active 48080 process was intentionally left untouched; it must be restarted to load the newly integrated modules.

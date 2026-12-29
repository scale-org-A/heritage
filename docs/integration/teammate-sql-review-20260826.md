# Teammate SQL review — 2026-08-26

## Scope and source inventory

Reviewed source: `project0810fyxcx-integration-inherit-to-dev/project0810fyxcx-integration-inherit-to-dev`.

| File | Classification | Decision |
| --- | --- | --- |
| `heritage_ecosystem_migration.sql` | Six new `heritage_*` tables, five idempotent product-system seed rows, and menu permissions | `REQUIRES_MODIFICATION` |
| `inherit_migration.sql` | Seven new `inherit_*` tables, idempotent dictionary seed rows, and dynamic-menu entries | `REQUIRES_MODIFICATION` |
| `heritage_ecosystem_demo.sql` / `inherit_demo.sql` | Local demo data; includes product/service/inheritor inserts | `MANUAL_REVIEW` — not executed |
| `heritage_ecosystem_demo_cleanup.sql` / `inherit_demo_cleanup.sql` | `DELETE` cleanup scripts | `MANUAL_REVIEW` — not executed |
| `123.sql` / `heritage_ruoyi.sql` | Historical dump/init SQL | `MANUAL_REVIEW` — not executed |

## Encoding and destructive-operation audit

- Both candidate migrations are valid UTF-8, contain no replacement characters and no `???` runs: `SQL_ENCODING_CORRUPTION = NONE`.
- No candidate migration contains `DROP`, `TRUNCATE`, `DELETE`, `RENAME`, or unconstrained `UPDATE`.
- Neither candidate alters Marketplace/Mall/Cart/Address/Order tables. `inherit_inheritor_product_relation` only records a logical `spu_id` reference and does not alter `product_spu`: `MARKETPLACE_SCHEMA_CONFLICT = NONE`.
- Neither candidate changes `member_user`, `system_users`, social-user/client tables, roles, or role-menu relations.

## Local schema check

Local target: `heritage_ruoyi` on the configured local MySQL instance.

- Database charset/collation: `utf8mb4` / `utf8mb4_unicode_ci`.
- All six proposed `heritage_*` tables and all seven proposed `inherit_*` tables are `NOT_EXISTS`.
- Existing `system_menu`, `system_dict_type`, and `system_dict_data` structures are compatible with the candidate inserts.
- Existing legacy `heritage_*` tables are distinct from the six new table names.

## Execution set

The reviewed execution files will preserve the source table definitions and idempotent data seeds, while excluding every `system_menu` statement:

- The imported admin Vue pages/controllers are not yet complete enough to expose those routes safely.
- No role gets new permissions in this run; no existing menu is renamed, reset, or removed.
- The excluded menu statements remain in the teammate source for a later dedicated Admin integration.

Required prerequisite: a verified `mysqldump` backup under ignored `backup/db/` before applying either reviewed file.

## Backup checkpoint

- `DB_BACKUP = PASS`
- Backup file: `backup/db/heritage-platform-pre-teammate-sql-20260826.sql` (git-ignored)
- Scope: full schema and data dump of the configured local `heritage_ruoyi` database.
- Migration execution was not performed: the execution environment requires a separate explicit approval for persistent table/data creation.

## Admin controller review status

The teammate controller set includes deletion routes. Normal read/create/update routes are candidates for a later dedicated controller review; deletion endpoints require explicit logical-delete/reference-integrity verification before exposure. No deletion permission or controller route is enabled by this migration.

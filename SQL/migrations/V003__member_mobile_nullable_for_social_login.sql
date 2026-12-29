-- Pure WeChat social-login compatibility for the existing Member model.
-- Source of truth: SHOW CREATE TABLE member_user in heritage_ruoyi.
-- Forward-only migration. Run once through the project's migration process.

SET NAMES utf8mb4;

-- Keep varchar(11), utf8mb4_unicode_ci, the original comment, and the existing
-- uk_member_user_mobile (mobile, tenant_id, deleted) index. MySQL permits
-- multiple NULL values in this unique key, allowing social-only members.
ALTER TABLE `member_user`
    MODIFY COLUMN `mobile` varchar(11) COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号';

-- password intentionally remains NOT NULL and is populated with a BCrypt hash
-- by MemberUserService#createUserForSocialLogin.

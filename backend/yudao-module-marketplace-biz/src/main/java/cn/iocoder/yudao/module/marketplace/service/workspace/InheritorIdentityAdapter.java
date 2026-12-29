package cn.iocoder.yudao.module.marketplace.service.workspace;

/** Boundary for resolving a Member to an approved Inheritor profile. */
public interface InheritorIdentityAdapter {
    Long getInheritorIdByMemberId(Long memberId);
}

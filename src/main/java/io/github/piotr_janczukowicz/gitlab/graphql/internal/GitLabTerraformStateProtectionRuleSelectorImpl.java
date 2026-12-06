package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleAllowedFrom;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabTerraformStateProtectionRuleSelectorImpl implements GitLabTerraformStateProtectionRuleSelector {

    private final Cursor cursor;

    GitLabTerraformStateProtectionRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom() {
        return cursor.requiredScalar(
                "allowedFrom",
                LeafType.ofEnum(
                        GitLabTerraformStateProtectionRuleAllowedFrom::of,
                        GitLabTerraformStateProtectionRuleAllowedFrom.ANYWHERE));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite() {
        return cursor.requiredScalar(
                "minimumAccessLevelForWrite",
                LeafType.ofEnum(
                        GitLabTerraformStateProtectionRuleAccessLevel::of,
                        GitLabTerraformStateProtectionRuleAccessLevel.DEVELOPER));
    }

    @Override
    public String stateName() {
        return cursor.requiredScalar("stateName", LeafType.STRING);
    }
}

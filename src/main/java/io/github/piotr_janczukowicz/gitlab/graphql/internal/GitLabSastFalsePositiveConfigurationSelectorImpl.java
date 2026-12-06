package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSastFalsePositiveConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileRunMode;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSastFalsePositiveConfigurationSelectorImpl implements GitLabSastFalsePositiveConfigurationSelector {

    private final Cursor cursor;

    GitLabSastFalsePositiveConfigurationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> cweClasses() {
        return cursor.scalarList("cweClasses", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabSecurityScanProfileRunMode runMode() {
        return cursor.scalar(
                "runMode",
                LeafType.ofEnum(GitLabSecurityScanProfileRunMode::of, GitLabSecurityScanProfileRunMode.MANUAL));
    }

    @Override
    public @Nullable GitLabVulnerabilitySeverity severityLevel() {
        return cursor.scalar(
                "severityLevel", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }
}

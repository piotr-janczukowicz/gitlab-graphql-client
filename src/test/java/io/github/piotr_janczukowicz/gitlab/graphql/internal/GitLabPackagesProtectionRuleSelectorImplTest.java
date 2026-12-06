package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevelForDelete;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRulePackageType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackagesProtectionRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"minimumAccessLevelForDelete\":\"OWNER\""
            + "," + "\"minimumAccessLevelForPush\":\"MAINTAINER\"" + "," + "\"packageNamePattern\":\"x\"" + ","
            + "\"packageType\":\"CONAN\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackagesProtectionRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.minimumAccessLevelForDelete());
        values.add(selector.minimumAccessLevelForPush());
        values.add(selector.packageNamePattern());
        values.add(selector.packageType());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackagesProtectionRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackagesProtectionRuleSelectorImpl::new,
                GitLabPackagesProtectionRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabPackagesProtectionRuleAccessLevelForDelete.OWNER,
                        GitLabPackagesProtectionRuleAccessLevel.MAINTAINER,
                        "x",
                        GitLabPackagesProtectionRulePackageType.CONAN);
    }
}

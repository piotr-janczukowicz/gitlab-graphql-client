package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryProtectionTagRulePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerProtectionTagRuleSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"id\":\"x\"" + "," + "\"immutable\":true" + "," + "\"minimumAccessLevelForDelete\":\"MAINTAINER\""
                    + "," + "\"minimumAccessLevelForPush\":\"MAINTAINER\"" + "," + "\"tagNamePattern\":\"x\"" + ","
                    + "\"userPermissions\":{\"destroyContainerRegistryProtectionTagRule\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabContainerProtectionTagRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.immutable());
        values.add(selector.minimumAccessLevelForDelete());
        values.add(selector.minimumAccessLevelForPush());
        values.add(selector.tagNamePattern());
        values.add(selector.userPermissions(
                GitLabContainerRegistryProtectionTagRulePermissionsSelector
                        ::destroyContainerRegistryProtectionTagRule));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerProtectionTagRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerProtectionTagRuleSelectorImpl::new,
                GitLabContainerProtectionTagRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER,
                        GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER,
                        "x",
                        true);
    }
}

package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionRepositoryRuleAccessLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerProtectionRepositoryRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"minimumAccessLevelForDelete\":\"MAINTAINER\""
            + "," + "\"minimumAccessLevelForPush\":\"MAINTAINER\"" + "," + "\"repositoryPathPattern\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerProtectionRepositoryRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.minimumAccessLevelForDelete());
        values.add(selector.minimumAccessLevelForPush());
        values.add(selector.repositoryPathPattern());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerProtectionRepositoryRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerProtectionRepositoryRuleSelectorImpl::new,
                GitLabContainerProtectionRepositoryRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER,
                        GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER,
                        "x");
    }
}

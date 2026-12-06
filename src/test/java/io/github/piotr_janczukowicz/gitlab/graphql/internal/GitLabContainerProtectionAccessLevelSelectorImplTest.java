package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleAccessLevel;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerProtectionAccessLevelSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"immutable\":true" + "," + "\"minimumAccessLevelForDelete\":\"MAINTAINER\"" + ","
                    + "\"minimumAccessLevelForPush\":\"MAINTAINER\"" + "}";

    private static List<Object> readWithArguments(final GitLabContainerProtectionAccessLevelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.immutable());
        values.add(selector.minimumAccessLevelForDelete());
        values.add(selector.minimumAccessLevelForPush());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerProtectionAccessLevelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerProtectionAccessLevelSelectorImpl::new,
                GitLabContainerProtectionAccessLevelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER,
                        GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER);
    }
}

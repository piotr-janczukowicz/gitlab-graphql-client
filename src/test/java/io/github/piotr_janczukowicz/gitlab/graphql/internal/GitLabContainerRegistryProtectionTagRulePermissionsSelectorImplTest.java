package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabContainerRegistryProtectionTagRulePermissionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"destroyContainerRegistryProtectionTagRule\":true" + "}";

    private static List<Object> readWithArguments(
            final GitLabContainerRegistryProtectionTagRulePermissionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.destroyContainerRegistryProtectionTagRule());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabContainerRegistryProtectionTagRulePermissionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabContainerRegistryProtectionTagRulePermissionsSelectorImpl::new,
                GitLabContainerRegistryProtectionTagRulePermissionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true);
    }
}

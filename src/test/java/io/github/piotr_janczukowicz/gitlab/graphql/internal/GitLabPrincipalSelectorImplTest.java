package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPrincipalType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPrincipalSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"type\":\"USER\"" + ","
            + "\"user\":{\"active\": true}" + "," + "\"userRoleId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPrincipalSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.type());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userRoleId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPrincipalSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabPrincipalSelectorImpl::new, GitLabPrincipalSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabPrincipalType.USER, true, "x");
    }
}

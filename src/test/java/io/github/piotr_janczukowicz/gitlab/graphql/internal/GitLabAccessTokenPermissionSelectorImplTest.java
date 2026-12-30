package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPermissionBoundary;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAccessTokenPermissionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"action\":\"x\"" + "," + "\"boundaries\":[\"GROUP\"]" + ","
            + "\"category\":\"x\"" + "," + "\"categoryName\":\"x\"" + "," + "\"deprecated\":true" + ","
            + "\"description\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"replacedBy\":[\"x\"]" + ","
            + "\"resource\":\"x\"" + "," + "\"resourceDescription\":\"x\"" + "," + "\"resourceName\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAccessTokenPermissionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.action());
        values.add(selector.boundaries());
        values.add(selector.category());
        values.add(selector.categoryName());
        values.add(selector.deprecated());
        values.add(selector.description());
        values.add(selector.name());
        values.add(selector.replacedBy());
        values.add(selector.resource());
        values.add(selector.resourceDescription());
        values.add(selector.resourceName());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAccessTokenPermissionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAccessTokenPermissionSelectorImpl::new,
                GitLabAccessTokenPermissionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        List.of(GitLabPermissionBoundary.GROUP),
                        "x",
                        "x",
                        true,
                        "x",
                        "x",
                        List.of("x"),
                        "x",
                        "x",
                        "x");
    }
}

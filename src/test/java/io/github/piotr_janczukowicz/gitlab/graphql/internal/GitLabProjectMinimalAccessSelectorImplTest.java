package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectPermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMinimalAccessSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"nameWithNamespace\":\"x\""
            + "," + "\"userPermissions\":{\"adminAiCatalogItem\": true}" + "," + "\"webPath\":\"x\"" + ","
            + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectMinimalAccessSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.description());
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.nameWithNamespace());
        values.add(selector.userPermissions(GitLabProjectPermissionsSelector::adminAiCatalogItem));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectMinimalAccessSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectMinimalAccessSelectorImpl::new,
                GitLabProjectMinimalAccessSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", true, "x", "x");
    }
}

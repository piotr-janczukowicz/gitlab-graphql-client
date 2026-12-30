package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectInterfaceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"description\":\"x\"" + ","
            + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"nameWithNamespace\":\"x\""
            + "," + "\"userPermissions\":{\"adminAiCatalogItem\": true}" + "," + "\"webPath\":\"x\"" + ","
            + "\"webUrl\":\"x\"" + "," + "\"actualRepositorySizeLimit\":1.5" + "," + "\"__typename\":\"Project\"" + "}";

    private static List<Object> readWithArguments(final GitLabProjectInterfaceSelectorImpl selector) {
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
        values.add(selector.on(GitLabProjectSelector.class, GitLabProjectSelector::actualRepositorySizeLimit));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabProjectInterfaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabProjectInterfaceSelectorImpl::new,
                GitLabProjectInterfaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", true, "x", "x", 1.5);
    }
}

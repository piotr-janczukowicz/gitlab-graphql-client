package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupInterfaceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"fullName\":\"x\"" + ","
            + "\"fullPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"userPermissions\":{\"adminAiCatalogItemConsumer\": true}" + "," + "\"webPath\":\"x\"" + ","
            + "\"webUrl\":\"x\"" + "," + "\"achievementsPath\":\"x\"" + "," + "\"__typename\":\"Group\"" + "}";

    private static List<Object> readWithArguments(final GitLabGroupInterfaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.fullName());
        values.add(selector.fullPath());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.userPermissions(GitLabGroupPermissionsSelector::adminAiCatalogItemConsumer));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.on(GitLabGroupSelector.class, GitLabGroupSelector::achievementsPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupInterfaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupInterfaceSelectorImpl::new,
                GitLabGroupInterfaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", true, "x", "x", "x");
    }
}

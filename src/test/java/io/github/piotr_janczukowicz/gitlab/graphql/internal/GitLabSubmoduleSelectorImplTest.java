package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEntryType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSubmoduleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"flatPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\""
            + "," + "\"path\":\"x\"" + "," + "\"sha\":\"x\"" + "," + "\"treeUrl\":\"x\"" + "," + "\"type\":\"tree\""
            + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSubmoduleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.flatPath());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.sha());
        values.add(selector.treeUrl());
        values.add(selector.type());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSubmoduleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabSubmoduleSelectorImpl::new, GitLabSubmoduleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", GitLabEntryType.TREE, "x");
    }
}

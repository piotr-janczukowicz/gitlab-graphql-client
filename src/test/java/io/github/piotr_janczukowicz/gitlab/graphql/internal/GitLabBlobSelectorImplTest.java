package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEntryType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBlobSelectorImplTest {

    private static final String RESPONSE = "{" + "\"flatPath\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"lfsOid\":\"x\""
            + "," + "\"mode\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"path\":\"x\"" + "," + "\"sha\":\"x\"" + ","
            + "\"type\":\"tree\"" + "," + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabBlobSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.flatPath());
        values.add(selector.id());
        values.add(selector.lfsOid());
        values.add(selector.mode());
        values.add(selector.name());
        values.add(selector.path());
        values.add(selector.sha());
        values.add(selector.type());
        values.add(selector.webPath());
        values.add(selector.webUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBlobSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabBlobSelectorImpl::new, GitLabBlobSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x", "x", "x", "x", GitLabEntryType.TREE, "x", "x");
    }
}

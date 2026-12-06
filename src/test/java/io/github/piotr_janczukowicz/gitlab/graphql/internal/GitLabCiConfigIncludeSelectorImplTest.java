package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiConfigIncludeType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigIncludeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"blob\":\"x\"" + "," + "\"contextProject\":\"x\"" + ","
            + "\"contextSha\":\"x\"" + "," + "\"extra\":\"text\"" + "," + "\"location\":\"x\"" + "," + "\"raw\":\"x\""
            + "," + "\"type\":\"remote\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigIncludeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.blob());
        values.add(selector.contextProject());
        values.add(selector.contextSha());
        values.add(selector.extra());
        values.add(selector.location());
        values.add(selector.raw());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigIncludeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiConfigIncludeSelectorImpl::new,
                GitLabCiConfigIncludeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly("x", "x", "x", GitLabJson.of("text"), "x", "x", GitLabCiConfigIncludeType.REMOTE);
    }
}

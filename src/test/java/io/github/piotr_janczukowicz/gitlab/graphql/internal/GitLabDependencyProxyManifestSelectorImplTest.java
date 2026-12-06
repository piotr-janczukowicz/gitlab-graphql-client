package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDependencyProxyManifestStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDependencyProxyManifestSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"digest\":\"x\""
            + "," + "\"fileName\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"imageName\":\"x\"" + "," + "\"size\":\"x\""
            + "," + "\"status\":\"DEFAULT\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabDependencyProxyManifestSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.digest());
        values.add(selector.fileName());
        values.add(selector.id());
        values.add(selector.imageName());
        values.add(selector.size());
        values.add(selector.status());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDependencyProxyManifestSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDependencyProxyManifestSelectorImpl::new,
                GitLabDependencyProxyManifestSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        "x",
                        GitLabDependencyProxyManifestStatus.DEFAULT,
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}

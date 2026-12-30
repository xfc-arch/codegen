/*
 Copyright (C) 2026 xfc_arch.com

 This program is free software: you can redistribute it and/or modify
 it under the terms of the GNU General Public License as published by
 the Free Software Foundation, either version 3 of the License, or
  any later version.

 This program is distributed in the hope that it will be useful,
 but WITHOUT ANY WARRANTY; without even the implied warranty of
 MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 GNU General Public License for more details.

 You should have received a copy of the GNU General Public License
 along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
import com.xfc_arch.codegen.domain.agents.spring.SpringAgents
import com.xfc_arch.codegen.domain.core.classes.LangType
import com.xfc_arch.codegen.domain.core.dsl.dsl
import com.xfc_arch.codegen.domain.core.modules.gradle
import com.xfc_arch.codegen.domain.exporters.openapi.OpenAPIPlugin
import com.xfc_arch.codegen.domain.exporters.spec.SpecMarkdownPlugin
import com.xfc_arch.codegen.domain.exporters.spec.UmlType
import com.xfc_arch.codegen.utils.getAbsolutePath
import com.xfc_arch.codegen.utils.getCanonicalPath

fun main() {
    dsl {
        runConfig {
            modelPath = getAbsolutePath("codegen/samples/sample4/models")
            outPath = getAbsolutePath("codegen/samples/sample4/out")
            pluginOutPath = getAbsolutePath("codegen/samples/sample4/plugin_out")
        }

        fileHeader("""
            Copyright (C) 2026 xfc_arch.com            
        """)

        plugins {
            include(OpenAPIPlugin())
            include(SpecMarkdownPlugin())
            include(SpecMarkdownPlugin("uml", UmlType.Mermaid))
        }

        gradle("KotlinSpringSample", langType = LangType.Kotlin) {
            basePackage("com.example.demo")

            filters {
                attributes {
                    dataObject { attribute -> true }
                }
            }

            agents {
                include(SpringAgents())
            }

            sub("share") {
                packages {
                    include("domain.values")
                    include("domain.data")
                    include("domain.dto")
                    include("domain.tables")
                }
            }

            sub("microservice1") {
                packages {
                    include("microservice1")
                    include("domain.services")
                }
            }

            sub("microservice2") {
                packages {
                    include("microservice2")
                }
            }
        }
    }
}